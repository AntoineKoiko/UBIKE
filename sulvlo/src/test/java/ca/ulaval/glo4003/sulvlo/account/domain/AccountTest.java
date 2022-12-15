package ca.ulaval.glo4003.sulvlo.account.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Identification;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.EMAIL;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountTest {
    @Mock
    private Credentials credentials;
    @Mock
    private Identification identification;
    @InjectMocks
    private Account account;

    @Test
    void givenValidAccountLoginDto_whenGenerateToken_thenValidTokenIsGenerated() {
        //given
        Token expectedToken = mock(Token.class);
        AccountLoginDto accountLoginDto = validCredentialFor(expectedToken);
        //when
        Token token = account.generateToken(accountLoginDto);
        //then
        Assertions.assertEquals(expectedToken, token);
    }

    @Test
    void givenAccountWithSameIdentification_whenValidateDuplicate_thenAccountAreTheSame() {
        //given
        Account otherAccount = new Account(identification, credentials);
        when(identification.compare(identification)).thenReturn(true);
        //when
        Executable validateDuplicate = () -> account.validateDuplicate(otherAccount);
        //then
        Assertions.assertThrows(AccountException.class, validateDuplicate);
    }

    @Test
    void givenAccountWithDifferentIdentification_whenValidateDuplicate_thenAccountAreValid() {
        //given
        Identification otherIdentification = mock(Identification.class);
        Account otherAccount = new Account(otherIdentification, credentials);
        when(identification.compare(otherIdentification)).thenReturn(false);
        //when
        Executable validateDuplicate = () -> account.validateDuplicate(otherAccount);
        //then
        Assertions.assertDoesNotThrow(validateDuplicate);
    }

    @Test
    void givenInvalidAccountLoginDto_whenGenerateToken_thenValidTokenIsGenerated() {
        //given
        Token expectedToken = mock(Token.class);
        validCredentialFor(expectedToken);
        //when
        Executable generateToken = () -> account.generateToken(new AccountLoginDto(EMAIL, UUID.randomUUID().toString()));
        //then
        Assertions.assertThrows(AccountException.class, generateToken);
    }

    private AccountLoginDto validCredentialFor(Token expectedToken) {
        AccountLoginDto accountLoginDto = new AccountLoginDto(EMAIL, "pwd");
        lenient().when(credentials.generateToken()).thenReturn(expectedToken);
        lenient().when(credentials.compare(accountLoginDto)).thenReturn(true);
        return accountLoginDto;
    }
}