package ca.ulaval.glo4003.sulvlo.app.integration.payment;

import ca.ulaval.glo4003.sulvlo.payment.api.request.CreditInfoCreationRequest;
import ca.ulaval.glo4003.sulvlo.payment.api.request.OrderPaymentRequest;
import ca.ulaval.glo4003.sulvlo.payment.api.request.PassCreationRequest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import jakarta.ws.rs.core.HttpHeaders;

import static ca.ulaval.glo4003.sulvlo.app.integration.ServerTestIT.IT_TEST_PORT;
import static ca.ulaval.glo4003.sulvlo.app.integration.account.AccountRequestHelper.ACCOUNT_ID_HEADER;

public class PaymentRequestHelper {

    public static io.restassured.response.Response createPassOrder(PassCreationRequest passCreationRequest,
                                                                   String userId, String token)
            throws JsonProcessingException {
        return RestAssured.given()
                .header("Content-Type", "application/json")
                .header(ACCOUNT_ID_HEADER, userId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .port(IT_TEST_PORT)
                .body(new ObjectMapper().writeValueAsString(passCreationRequest)).urlEncodingEnabled(false).post("/api/order/pass:add");
    }

    public static Response payOrder(String paymentNumber, String userId, String token)
            throws JsonProcessingException {
        OrderPaymentRequest orderPaymentRequest = new OrderPaymentRequest();
        orderPaymentRequest.setPaymentInfoNumber(paymentNumber);
        return RestAssured.given()
                .header("Content-Type", "application/json")
                .header(ACCOUNT_ID_HEADER, userId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .port(IT_TEST_PORT)
                .urlEncodingEnabled(false)
                .body(new ObjectMapper().writeValueAsString(orderPaymentRequest)).post("/api/order:pay");
    }

    public static Response createPaymentInfo(
            CreditInfoCreationRequest creditInfoCreationRequest,
            String userId, String token)
            throws JsonProcessingException {
        return RestAssured.given()
                .header("Content-Type", "application/json")
                .header(ACCOUNT_ID_HEADER, userId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .port(IT_TEST_PORT)
                .body(new ObjectMapper().writeValueAsString(creditInfoCreationRequest)).post("/api/payments/create");
    }

    public static PassCreationRequest getPassCreationRequest() {
        PassCreationRequest passCreationRequest = new PassCreationRequest();
        passCreationRequest.setFrequency("UNLIMITED");
        passCreationRequest.setBillingType("AFTER_EACH_USE");
        passCreationRequest.setTerm("A2022");
        passCreationRequest.setPassTimeDuration("OPTION_10_MINUTES");
        return passCreationRequest;
    }

    public static CreditInfoCreationRequest createCreditInfoRequest() {
        CreditInfoCreationRequest creditInfoCreationRequest = new CreditInfoCreationRequest();
        creditInfoCreationRequest.setCardCvc("533");
        creditInfoCreationRequest.setCardExpiration("05/99");
        creditInfoCreationRequest.setCardNumber("5298378387999261");
        return creditInfoCreationRequest;
    }
}
