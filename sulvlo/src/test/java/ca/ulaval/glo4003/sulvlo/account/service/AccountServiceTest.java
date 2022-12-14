package ca.ulaval.glo4003.sulvlo.account.service;

import ca.ulaval.glo4003.sulvlo.account.domain.Account;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountFactory;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountLoginDto;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountRepository;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Gender;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Role;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {
    @Mock
    private AccountFactory accountFactory;
    @Mock
    private AccountRepository accountRepository;
    @InjectMocks
    private AccountService accountService;

    private static Optional<Account> getAccount(AccountLoginDto accountLoginDto) {
        Optional<Account> loginAccount = Optional.of(mock(Account.class));
        Token token = mock(Token.class);
        when(token.tokenNumber()).thenReturn(UUID.randomUUID().toString());
        when(loginAccount.get().generateToken(accountLoginDto)).thenReturn(token);
        return loginAccount;
    }

    @Test
    void givenAccountCreationDto_whenCreateAccount_thenNewAccountFromFactoryIsSaved() {
        //given
        AccountCreationDto accountCreationDto = new AccountCreationDto(FIRST_NAME, LAST_NAME, BIRTH_DATE, Gender.MALE, IDUL, EMAIL, PASSWORD, Role.TECH);
        Account newAcount = mock(Account.class);
        when(accountFactory.createAccount(accountCreationDto)).thenReturn(newAcount);
        //when
        accountService.createAccount(accountCreationDto);
        //then
        verify(accountRepository).save(newAcount);
    }

    @Test
    void givenValidAccountLoginDto_whenCreateAccount_thenLoginAccountIsUpdated() {
        //given
        AccountLoginDto accountLoginDto = new AccountLoginDto(EMAIL, PASSWORD);
        Optional<Account> loginAccount = getAccount(accountLoginDto);
        when(accountRepository.findByIdul(IDUL)).thenReturn(loginAccount);
        //when
        accountService.login(accountLoginDto, IDUL);
        //then
        verify(accountRepository).update(loginAccount.get());
    }

    @Test
    void givenValidAccountLoginDto_whenCreateAccount_thenTokenIsGenerated() {
        //given
        AccountLoginDto accountLoginDto = new AccountLoginDto(EMAIL, PASSWORD);
        Optional<Account> loginAccount = getAccount(accountLoginDto);
        when(accountRepository.findByIdul(IDUL)).thenReturn(loginAccount);

        //when
        accountService.login(accountLoginDto, IDUL);
        //then
        verify(loginAccount.get()).generateToken(accountLoginDto);
    }
}