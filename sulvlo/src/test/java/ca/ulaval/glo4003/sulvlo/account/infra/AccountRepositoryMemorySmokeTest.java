package ca.ulaval.glo4003.sulvlo.account.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.*;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Gender;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Role;
import ca.ulaval.glo4003.sulvlo.account.infra.memory.*;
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
		CredentialDtoDao credentialDtoDao = new CredentialDaoImpl(new ArrayList<>());
		IdentificationDtoDao identificationDtoDao = new IdentificationDaoImpl(new ArrayList<>());
		AccountIdDtoDao accountIdDtoDao = new AccountIdDtoDaoImpl(new ArrayList<>());
		accountRepository = new AccountRepositoryImpl(credentialDtoDao, identificationDtoDao, accountMemoryAssembler,
				accountIdDtoDao);
	}

	@Test
	void givenIdulNotInAnyAccounts_whenFindByIdul_thenNoAccountIsFound() throws AccountException {
		//given
		AccountId accountId = new AccountId("SEBEV");
		//when
		Optional<Account> account = accountRepository.findByAccountId(accountId);
		//then
		Assertions.assertTrue(account.isEmpty());
	}

	@Test
	void givenIdulNotInAnyAccounts_whenSave_thenAccountCanBeRetrieviedAndIsDuplicate() throws AccountException {
		//given
		Idul idul = getIDUL();
		Account newAccount = createAccount(idul);
		//when
		accountRepository.save(newAccount);
		//then
		Account retrievedAccount = accountRepository.findByAccountId(new AccountId(idul)).orElseThrow();
		Assertions.assertThrows(AccountException.class,
				() -> retrievedAccount.validateDuplicate(newAccount));
	}

	private Account createAccount(Idul idul) throws AccountException {
		AccountCreationDto accountCreationDto =
				new AccountCreationDto(FIRST_NAME, LAST_NAME, BIRTH_DATE, Gender.FEMALE, idul, getEmail(), PASSWORD,
						Role.CLIENT);
		return accountFactory.createAccount(accountCreationDto);
	}

	@Test
	void given2SameAccount_whenSave_thenDuplicateAccountCannotBeSaved() throws AccountException {
		//given
		Idul idul = getIDUL();
		Account newAccount = createAccount(idul);
		Account duplicateAccount = createAccount(idul);
		//when
		accountRepository.save(newAccount);
		//then
		Assertions.assertThrows(AccountException.class,
				() -> accountRepository.save(duplicateAccount));
	}

	@Test
	void givenSavedAccount_whenUpdate_thenSavedAccountDataIsUpdated() throws AccountException {
		//given
		Idul idul = getIDUL();
		Account savedAccount = createAccount(idul);
		accountRepository.save(savedAccount);
		Token newAccountToken = savedAccount.generateToken(new AccountLoginDto(getEmail(), PASSWORD));
		//when
		accountRepository.update(savedAccount);
		//then
		Account updatedAccount = accountRepository.findByAccountId(new AccountId(idul)).orElseThrow();
		Assertions.assertEquals(newAccountToken, updatedAccount.getCredentials().getActiveToken().orElse(null));
	}
}