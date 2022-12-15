package ca.ulaval.glo4003.sulvlo.account.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.*;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Gender;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Role;
import ca.ulaval.glo4003.sulvlo.account.infra.memory.AccountMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.account.infra.memory.AccountRepositoryImpl;
import ca.ulaval.glo4003.sulvlo.account.infra.memory.CredentialDaoImpl;
import ca.ulaval.glo4003.sulvlo.account.infra.memory.IdentificationDaoImpl;
import ca.ulaval.glo4003.sulvlo.account.service.AccountCreationDto;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Optional;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.*;

@ExtendWith(MockitoExtension.class)
class AccountRepositoryMemorySmokeTest {

    private AccountRepository accountRepository;
    private AccountFactory accountFactory;

    @BeforeEach
    void setUpInMemoryRepository() {
        accountFactory = new AccountFactory(new LoginTokenFactory());
        AccountMemoryAssembler accountMemoryAssembler = new AccountMemoryAssembler(new LoginTokenFactory());
        CredentialDao credentialDao = new CredentialDaoImpl(new ArrayList<>(), accountMemoryAssembler);
        IdentificationDao identificationDao = new IdentificationDaoImpl(new ArrayList<>());
        accountRepository = new AccountRepositoryImpl(credentialDao, identificationDao, accountMemoryAssembler);
    }

    @Test
    void givenIdulNotInAnyAccounts_whenFindByIdul_thenNoAccountIsFound() {
        //given
        Idul idul = new Idul("SEBEV");
        //when
        Optional<Account> account = accountRepository.findByIdul(idul);
        //then
        Assertions.assertTrue(account.isEmpty());
    }

    @Test
    void givenIdulNotInAnyAccounts_whenSave_thenAccountCanBeRetrieviedAndIsDuplicate() {
        //given
        Idul idul = IDUL;
        Account newAccount = createAccount(idul);
        //when
        accountRepository.save(newAccount);
        //then
        Optional<Account> retrievedAccount = accountRepository.findByIdul(idul);
        Assertions.assertThrows(AccountException.class,
                () -> retrievedAccount.ifPresent(account -> account.validateDuplicate(newAccount)));
    }

    @Test
    void given2SameAccount_whenSave_thenDuplicateAccountCannotBeSaved() {
        //given
        Idul idul = IDUL;
        Account newAccount = createAccount(idul);
        Account duplicateAccount = createAccount(idul);
        //when
        accountRepository.save(newAccount);
        //then
        Assertions.assertThrows(AccountException.class,
                () -> accountRepository.save(duplicateAccount));
    }

    @Test
    void givenSavedAccount_whenUpdate_thenSavedAccountDataIsUpdated() {
        //given
        Idul idul = IDUL;
        Account savedAccount = createAccount(idul);
        accountRepository.save(savedAccount);
        Token newAccountToken = savedAccount.generateToken(new AccountLoginDto(EMAIL, PASSWORD));
        //when
        accountRepository.update(savedAccount);
        //then
        Account updatedAccount = accountRepository.findByIdul(idul).orElseThrow();
        Assertions.assertEquals(newAccountToken, updatedAccount.getCredentials().getActiveToken().orElse(null));
    }

    private Account createAccount(Idul idul) {
        AccountCreationDto accountCreationDto =
                new AccountCreationDto(FIRST_NAME, LAST_NAME, BIRTH_DATE, Gender.FEMALE, idul, EMAIL, PASSWORD, Role.CLIENT);
        return accountFactory.createAccount(accountCreationDto);
    }
}