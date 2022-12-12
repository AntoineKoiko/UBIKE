package ca.ulaval.glo4003.sulvlo.app.integration.account;

import ca.ulaval.glo4003.exception.api.response.ErrorExceptionResponse;
import ca.ulaval.glo4003.sulvlo.account.api.request.ClientAccountCreationRequest;
import ca.ulaval.glo4003.sulvlo.app.integration.ServerTestIT;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static ca.ulaval.glo4003.sulvlo.app.integration.account.AccountRequestHelper.createAccount;
import static ca.ulaval.glo4003.sulvlo.app.integration.account.AccountRequestHelper.getUserCreationRequest;


public class AccountCreateTestIT extends ServerTestIT {

    @Test
    void whenCreateUser_thenOk() throws JsonProcessingException {
        ClientAccountCreationRequest clientAccountCreationRequest = getUserCreationRequest();

        createAccount(clientAccountCreationRequest).then()
                .assertThat().statusCode(204);
    }

    @Test
    void whenCreateBadUserWithEmail_thenException() throws JsonProcessingException {
        ClientAccountCreationRequest userCreationRequest = getUserCreationRequest();
        userCreationRequest.setEmail("");

        ErrorExceptionResponse errorException = createAccount(userCreationRequest).as(ErrorExceptionResponse.class);

        Assertions.assertEquals("field 'email' is empty or null. Update your request.",
                errorException.getDescription());
    }

    @Test
    void whenCreateDuplicateAccount_thenException() throws JsonProcessingException {
        createAccount(getUserCreationRequest());
        ErrorExceptionResponse errorException = createAccount(getUserCreationRequest()).as(ErrorExceptionResponse.class);

        Assertions.assertEquals("Duplicate account found !",
                errorException.getDescription());
    }
}
