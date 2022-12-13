package ca.ulaval.glo4003.sulvlo.app.integration.account;

import ca.ulaval.glo4003.sulvlo.account.api.request.AccountLoginRequest;
import ca.ulaval.glo4003.sulvlo.account.api.request.ClientAccountCreationRequest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;

import static ca.ulaval.glo4003.sulvlo.app.integration.ServerTestIT.IT_TEST_PORT;

public class AccountRequestHelper {

    public static final String ACCOUNT_ID_HEADER = "USER_ID";

    public static ClientAccountCreationRequest getUserCreationRequest() {
        ClientAccountCreationRequest clientAccountCreationRequest = new ClientAccountCreationRequest();
        clientAccountCreationRequest.setEmail("asdas@gmail.com");
        clientAccountCreationRequest.setBirthDate("2000-12-25");
        clientAccountCreationRequest.setFirstName("bob");
        clientAccountCreationRequest.setLastName("mighty");
        clientAccountCreationRequest.setGender("MALE");
        clientAccountCreationRequest.setiDUL("SEBEV01");
        clientAccountCreationRequest.setPassword("1234");
        return clientAccountCreationRequest;
    }

    public static io.restassured.response.Response createAccount(ClientAccountCreationRequest clientAccountCreationRequest)
            throws JsonProcessingException {
        return RestAssured.given()
                .header("Content-Type", "application/json")
                .port(IT_TEST_PORT)
                .body(new ObjectMapper().writeValueAsString(clientAccountCreationRequest)).post("/api/accounts/create");
    }

    public static io.restassured.response.Response loginAccount(AccountLoginRequest accountLoginRequest, String idul)
            throws JsonProcessingException {
        return RestAssured.given()
                .header("Content-Type", "application/json")
                .port(IT_TEST_PORT)
                .header(ACCOUNT_ID_HEADER, idul)
                .body(new ObjectMapper().writeValueAsString(accountLoginRequest)).post("/api/accounts/login");
    }

}
