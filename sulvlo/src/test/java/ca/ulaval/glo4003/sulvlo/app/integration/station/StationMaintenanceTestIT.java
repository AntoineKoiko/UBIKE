package ca.ulaval.glo4003.sulvlo.app.integration.station;

import ca.ulaval.glo4003.exception.api.response.ErrorExceptionResponse;
import ca.ulaval.glo4003.sulvlo.account.api.request.AccountLoginRequest;
import ca.ulaval.glo4003.sulvlo.account.api.request.ClientAccountCreationRequest;
import ca.ulaval.glo4003.sulvlo.account.api.response.AccountLoginResponse;
import ca.ulaval.glo4003.sulvlo.app.integration.ServerTestIT;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationModeException;
import ca.ulaval.glo4003.sulvlo.user.api.response.BikeLeaseResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static ca.ulaval.glo4003.sulvlo.app.integration.account.AccountRequestHelper.*;
import static ca.ulaval.glo4003.sulvlo.app.integration.station.StationMaintenanceRequestHelper.markOk;
import static ca.ulaval.glo4003.sulvlo.app.integration.station.StationMaintenanceRequestHelper.markRepair;
import static ca.ulaval.glo4003.sulvlo.app.integration.user.LeaseRequestHelper.*;

public class StationMaintenanceTestIT extends ServerTestIT {
    private ClientAccountCreationRequest createdAccount;
    private String token;

    @BeforeEach
    void setup() throws JsonProcessingException {
        createdAccount = getUserCreationRequest();
        createAccount(createdAccount);
        token = loginAccount(new AccountLoginRequest(createdAccount.getEmail(),
                createdAccount.getPassword()), createdAccount.getiDUL())
                .as(AccountLoginResponse.class).getToken();
    }

    @Test
    void givenStation_whenMarkRepair_thenStationIsMarkedForRepair() throws JsonProcessingException {
        //given
        //when
        //then
        markRepair("Entrée PEPS #3", sulvloApp, createdAccount.getiDUL(), token)
                .then().statusCode(204);
    }

    @Test
    void givenNeedRepairStation_whenLeaseBike_thenException() throws JsonProcessingException {
        //given
        markRepair("Entrée PEPS #3", sulvloApp, createdAccount.getiDUL(), token);
        String leaseTokenNumber = payPassAndAuthorizeLease(createdAccount.getiDUL(), token, sulvloApp);
        //when
        String exceptionName = lease(createdAccount.getiDUL(), token, getLeaseRequest("Entrée PEPS #3",
                1, leaseTokenNumber))
                .as(ErrorExceptionResponse.class).getExceptionName();
        //then
        Assertions.assertEquals(StationModeException.class.getSimpleName(), exceptionName);
    }

    @Test
    void givenNeedRepairStation_whenNeedRepairStation_thenStationIsStillInRepair() throws JsonProcessingException {
        //given
        markRepair("Entrée PEPS #3", sulvloApp, createdAccount.getiDUL(), token);
        //when
        //then
        markRepair("Entrée PEPS #3", sulvloApp, createdAccount.getiDUL(), token)
                .then().statusCode(204);
    }

    @Test
    void givenNeedRepairStationAndTechUser_whenMarkOk_thenStationIsOk() throws JsonProcessingException {
        //given
        String techIdul = "SEBEY";
        String techToken = loginAccount(new AccountLoginRequest("tech@tech.com", "pwd"), techIdul).as(AccountLoginResponse.class).getToken();
        markRepair("Entrée PEPS #3", sulvloApp, techIdul, techToken);
        //when
        //then
        markOk("Entrée PEPS #3", sulvloApp, techIdul, techToken)
                .then().statusCode(204);
    }

    @Test
    void givenNeedRepairStationAndUser_whenMarkOk_thenException() throws JsonProcessingException {
        //given
        markRepair("Entrée PEPS #3", sulvloApp, createdAccount.getiDUL(), token);
        //when
        String exceptionName = markOk("Entrée PEPS #3", sulvloApp, createdAccount.getiDUL(), token)
                .as(ErrorExceptionResponse.class).getExceptionName();
        //then
        Assertions.assertEquals(StationModeException.class.getSimpleName(), exceptionName);
    }

    @Test
    void givenReparedSation_whenLeaseBike_thenBikeIsLeased() throws JsonProcessingException {
        //given
        String techIdul = "SEBEY";
        String techToken = loginAccount(new AccountLoginRequest("tech@tech.com", "pwd"), techIdul).as(AccountLoginResponse.class).getToken();
        markRepair("Entrée PEPS #3", sulvloApp, techIdul, techToken);
        markOk("Entrée PEPS #3", sulvloApp, techIdul, techToken);
        String leaseTokenNumber = payPassAndAuthorizeLease(createdAccount.getiDUL(), token, sulvloApp);
        //when
        //then
        lease(createdAccount.getiDUL(), token, getLeaseRequest("Entrée PEPS #3",
                1, leaseTokenNumber)).then().statusCode(200);
    }

    @Test
    void givenLeasedBikeAndStationInRepair_whenReturnBike_thenException() throws JsonProcessingException {
        //given
        Integer locationNumber = 1;
        String leaseTokenNumber = payPassAndAuthorizeLease(createdAccount.getiDUL(), token, sulvloApp);
        String bikeSerialNumber = lease(createdAccount.getiDUL(), token, getLeaseRequest("Entrée PEPS #3",
                locationNumber, leaseTokenNumber)).as(BikeLeaseResponse.class).getBikeSerialNumber();
        markRepair("Entrée PEPS #3", sulvloApp, createdAccount.getiDUL(), token);
        //when
        String exceptionName = returnBike(getReturnBikeRequest("Entrée PEPS #3", locationNumber, bikeSerialNumber)).as(ErrorExceptionResponse.class).getExceptionName();
        //then
        Assertions.assertEquals(StationModeException.class.getSimpleName(), exceptionName);
    }

    @Test
    void givenLeasedBikeAndStationInRepair_whenReturnBikeAtOtherStation_thenBikeIsReturned() throws JsonProcessingException {
        //given
        String leaseTokenNumber = payPassAndAuthorizeLease(createdAccount.getiDUL(), token, sulvloApp);
        String bikeSerialNumber = lease(createdAccount.getiDUL(), token, getLeaseRequest("Entrée PEPS #3",
                1, leaseTokenNumber)).as(BikeLeaseResponse.class).getBikeSerialNumber();
        markRepair("Entrée PEPS #3", sulvloApp, createdAccount.getiDUL(), token);
        returnBike(getReturnBikeRequest("Entrée PEPS #3", 1, bikeSerialNumber));
        //when
        //then
        returnBike(getReturnBikeRequest("Centre de service - Desjardins", 20, bikeSerialNumber)).then().statusCode(204);
    }
}
