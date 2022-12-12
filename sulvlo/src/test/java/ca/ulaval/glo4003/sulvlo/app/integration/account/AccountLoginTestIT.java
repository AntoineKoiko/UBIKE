package ca.ulaval.glo4003.sulvlo.app.integration.account;


import ca.ulaval.glo4003.sulvlo.account.api.request.AccountLoginRequest;
import ca.ulaval.glo4003.sulvlo.account.api.request.ClientAccountCreationRequest;
import ca.ulaval.glo4003.sulvlo.app.integration.ServerTestIT;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static ca.ulaval.glo4003.sulvlo.app.integration.account.AccountRequestHelper.*;

public class AccountLoginTestIT extends ServerTestIT {
    private ClientAccountCreationRequest currentAccount;

    public static AccountLoginRequest createAccountLoginRequest(String email, String pwd) {
        return new AccountLoginRequest(email, pwd);
    }

    @BeforeEach
    void setUp() throws JsonProcessingException {
        currentAccount = getUserCreationRequest();
        createAccount(currentAccount);
    }

    @Test
    void whenLogin_thenOk() throws JsonProcessingException {
        loginAccount(new AccountLoginRequest(currentAccount.getEmail(), currentAccount.getPassword()), currentAccount.getiDUL()).then()
                .assertThat().statusCode(200);
    }

    @Test
    void whenLoginExistingAccount_thenOk() throws JsonProcessingException {
        loginAccount(new AccountLoginRequest("tech@tech.com", "pwd"), "SEBEY").then()
                .assertThat().statusCode(200);
    }

    @Test
    void whenLoginWithBadPassword_thenFail() throws JsonProcessingException {
        loginAccount(new AccountLoginRequest(currentAccount.getEmail(), "notPwd"), currentAccount.getiDUL()).then()
                .assertThat().statusCode(400);
    }

    @Test
    void whenLoginWithBadEmail_thenFail() throws JsonProcessingException {
        loginAccount(new AccountLoginRequest("not an email", currentAccount.getPassword()), currentAccount.getiDUL()).then()
                .assertThat().statusCode(400);
    }
}
