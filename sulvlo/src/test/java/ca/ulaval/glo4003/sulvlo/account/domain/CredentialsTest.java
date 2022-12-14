package ca.ulaval.glo4003.sulvlo.account.domain;

import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.EMAIL;
import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.PASSWORD;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CredentialsTest {
    @Mock
    private LoginTokenFactory loginTokenFactory;
    @Mock
    private Token token;

    @Test
    void givenCredentialWithNoToken_whenGenerateToken_thenTokenIsGeneratedFromFactory() {
        //given
        Credentials credentials = new Credentials(PASSWORD, EMAIL, loginTokenFactory, Optional.empty());
        when(loginTokenFactory.createToken()).thenReturn(token);
        //when
        Token newToken = credentials.generateToken();
        //then
        Assertions.assertEquals(token, newToken);
    }

    @Test
    void givenCredentialWithTokenAndSameTokenNumber_whenIsValidToken_thenTokenNumberIsValid() {
        //given
        String tokenNumber = UUID.randomUUID().toString();
        Credentials credentials = new Credentials(PASSWORD, EMAIL, loginTokenFactory, Optional.of(token));
        when(token.isValid(tokenNumber)).thenReturn(true);
        //when
        boolean isValidToken = credentials.isValidToken(tokenNumber);
        //then
        Assertions.assertTrue(isValidToken);
    }

    @Test
    void givenCredentialWithTokenAndNotSameTokenNumber_whenIsValidToken_thenTokenNumberIsNotValid() {
        //given
        String tokenNumber = UUID.randomUUID().toString();
        Credentials credentials = new Credentials(PASSWORD, EMAIL, loginTokenFactory, Optional.of(token));
        when(token.isValid(tokenNumber)).thenReturn(false);
        //when
        boolean isValidToken = credentials.isValidToken(tokenNumber);
        //then
        Assertions.assertFalse(isValidToken);
    }

    @Test
    void givenCredentialsAndLoginInfoWithSameEmailandPassword_whenCompare_thenCredentialsAreTheSame() {
        //given
        Credentials credentials = new Credentials(PASSWORD, EMAIL, loginTokenFactory, Optional.empty());
        AccountLoginDto accountLoginDto = new AccountLoginDto(EMAIL, PASSWORD);
        //when
        boolean isSame = credentials.compare(accountLoginDto);
        //then
        Assertions.assertTrue(isSame);
    }
}