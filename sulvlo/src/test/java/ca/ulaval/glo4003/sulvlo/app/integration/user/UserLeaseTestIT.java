package ca.ulaval.glo4003.sulvlo.app.integration.user;

import ca.ulaval.glo4003.exception.api.response.ErrorExceptionResponse;
import ca.ulaval.glo4003.sulvlo.account.api.request.AccountLoginRequest;
import ca.ulaval.glo4003.sulvlo.account.api.request.ClientAccountCreationRequest;
import ca.ulaval.glo4003.sulvlo.account.api.response.AccountLoginResponse;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.app.integration.ServerTestIT;
import ca.ulaval.glo4003.sulvlo.payment.api.response.NewPaymentResponse;
import ca.ulaval.glo4003.sulvlo.user.api.response.BikeLeaseResponse;
import ca.ulaval.glo4003.sulvlo.user.domain.exception.LeaseException;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static ca.ulaval.glo4003.sulvlo.app.integration.account.AccountRequestHelper.*;
import static ca.ulaval.glo4003.sulvlo.app.integration.payment.PaymentRequestHelper.*;
import static ca.ulaval.glo4003.sulvlo.app.integration.user.LeaseRequestHelper.*;

public class UserLeaseTestIT extends ServerTestIT {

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
    void givenNoPass_whenAuthorizeLease_thenException() {
        //given
        //when
        String exceptionName = authorizeLease(createdAccount.getiDUL(), token).as(ErrorExceptionResponse.class).getExceptionName();
        //then
        Assertions.assertEquals(LeaseException.class.getSimpleName(), exceptionName);
    }

    @Test
    void givenUnPayedPass_whenAuthorizeLease_thenException() throws JsonProcessingException {
        //given
        createPassOrder(getPassCreationRequest(), createdAccount.getiDUL(), token);
        createPaymentInfo(createCreditInfoRequest(), createdAccount.getiDUL(), token);
        //when
        String exceptionName = authorizeLease(createdAccount.getiDUL(), token).as(ErrorExceptionResponse.class).getExceptionName();
        //then
        Assertions.assertEquals(LeaseException.class.getSimpleName(), exceptionName);
    }

    @Test
    void givenPayedPass_whenAuthorizeLease_thenLeaseTokenIsGenerated() throws JsonProcessingException {
        //given
        createPassOrder(getPassCreationRequest(), createdAccount.getiDUL(), token);
        String paymentNumber = createPaymentInfo(createCreditInfoRequest(), createdAccount.getiDUL(), token).as(NewPaymentResponse.class)
                .getPaymentNumber();
        payOrder(paymentNumber, createdAccount.getiDUL(), token);
        //when
        authorizeLease(createdAccount.getiDUL(), token);
        Optional<String> leaseTokenNumber = findLeaseTokenNumber(sulvloApp, new Idul(createdAccount.getiDUL()));
        //then
        Assertions.assertTrue(leaseTokenNumber.isPresent());
    }

    @Test
    void givenPayedPassWithLeaseToken_whenLease_thenBikeIsLeased() throws JsonProcessingException {
        //given
        String leaseTokenNumber = payPassAndAuthorizeLease();
        //when
        //then
        lease(createdAccount.getiDUL(), token, getLeaseRequest("Entrée PEPS #3", 1, leaseTokenNumber)).then()
                .statusCode(200);
    }

    @Test
    void givenLeasedBike_whenReturn_thenBikeIsReturned() throws JsonProcessingException {
        //given
        String stationName = "Entrée PEPS #3";
        Integer locationNumber = 1;
        String leaseTokenNumber = payPassAndAuthorizeLease();
        String bikeSerialNumber = lease(createdAccount.getiDUL(), token,
                getLeaseRequest(stationName, locationNumber, leaseTokenNumber))
                .as(BikeLeaseResponse.class).getBikeSerialNumber();
        //when
        //then
        returnBike(getReturnBikeRequest(stationName, locationNumber, bikeSerialNumber)).then()
                .statusCode(204);
    }

    private String payPassAndAuthorizeLease() throws JsonProcessingException {
        createPassOrder(getPassCreationRequest(), createdAccount.getiDUL(), token);
        String paymentNumber = createPaymentInfo(createCreditInfoRequest(), createdAccount.getiDUL(), token).as(NewPaymentResponse.class)
                .getPaymentNumber();
        payOrder(paymentNumber, createdAccount.getiDUL(), token);
        authorizeLease(createdAccount.getiDUL(), token);
        return findLeaseTokenNumber(sulvloApp, new Idul(createdAccount.getiDUL())).get();
    }
}
