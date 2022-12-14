package ca.ulaval.glo4003.sulvlo.app.integration.user;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.app.SulvloApp;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import ca.ulaval.glo4003.sulvlo.payment.api.response.NewPaymentResponse;
import ca.ulaval.glo4003.sulvlo.user.api.request.LeaseRequest;
import ca.ulaval.glo4003.sulvlo.user.api.request.ReturnBikeRequest;
import ca.ulaval.glo4003.sulvlo.user.domain.UserRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import jakarta.ws.rs.core.HttpHeaders;

import java.util.Optional;

import static ca.ulaval.glo4003.sulvlo.app.integration.ServerTestIT.IT_TEST_PORT;
import static ca.ulaval.glo4003.sulvlo.app.integration.account.AccountRequestHelper.ACCOUNT_ID_HEADER;
import static ca.ulaval.glo4003.sulvlo.app.integration.payment.PaymentRequestHelper.*;

public class LeaseRequestHelper {
    public static io.restassured.response.Response authorizeLease(String accountId, String token) {
        return RestAssured.given()
                .port(IT_TEST_PORT)
                .header("Content-Type", "application/json")
                .header(ACCOUNT_ID_HEADER, accountId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .urlEncodingEnabled(false)
                .get("/api/user/lease:authorize");
    }

    public static Optional<String> findLeaseTokenNumber(SulvloApp sulvloApp, Idul idul) {
        return sulvloApp.getServiceLocator().dependencyFor(UserRepository.class)
                .findUserByIdul(idul).getLeaseToken().map(Token::tokenNumber);
    }

    public static io.restassured.response.Response lease(String accountId, String token, LeaseRequest leaseRequest)
            throws JsonProcessingException {
        return RestAssured.given()
                .port(IT_TEST_PORT)
                .header("Content-Type", "application/json")
                .header(ACCOUNT_ID_HEADER, accountId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .body(new ObjectMapper().writeValueAsString(leaseRequest))
                .urlEncodingEnabled(false)
                .post("/api/user/bike:lease");
    }

    public static LeaseRequest getLeaseRequest(String stationName, Integer locationNumber, String leaseTokenNumber) {
        LeaseRequest leaseRequest = new LeaseRequest();
        leaseRequest.setLocationNumber(locationNumber);
        leaseRequest.setStationName(stationName);
        leaseRequest.setLeaseTokenNumber(leaseTokenNumber);
        return leaseRequest;
    }

    public static io.restassured.response.Response returnBike(ReturnBikeRequest returnBikeRequest)
            throws JsonProcessingException {
        return RestAssured.given()
                .port(IT_TEST_PORT)
                .header("Content-Type", "application/json")
                .body(new ObjectMapper().writeValueAsString(returnBikeRequest))
                .urlEncodingEnabled(false)
                .post("/api/user/bike:return");
    }

    public static ReturnBikeRequest getReturnBikeRequest(String stationName, Integer locationNumber, String bikeSerialNumber) {
        ReturnBikeRequest returnBikeRequest = new ReturnBikeRequest();
        returnBikeRequest.setBikeSerialNumber(bikeSerialNumber);
        returnBikeRequest.setLocationNumber(locationNumber);
        returnBikeRequest.setStationName(stationName);
        return returnBikeRequest;
    }

    public static String payPassAndAuthorizeLease(String idul, String token, SulvloApp sulvloApp) throws JsonProcessingException {
        createPassOrder(getPassCreationRequest(), idul, token);
        String paymentNumber = createPaymentInfo(createCreditInfoRequest(), idul, token).as(NewPaymentResponse.class)
                .getPaymentNumber();
        payOrder(paymentNumber, idul, token);
        authorizeLease(idul, token);
        return findLeaseTokenNumber(sulvloApp, new Idul(idul)).get();
    }
}
