package ca.ulaval.glo4003.sulvlo.app.account;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.sulvlo.account.domain.Account;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountFactory;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountRepository;
import ca.ulaval.glo4003.sulvlo.account.domain.LoginTokenFactory;
import ca.ulaval.glo4003.sulvlo.account.infra.*;
import ca.ulaval.glo4003.sulvlo.account.infra.memory.AccountMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.account.infra.memory.AccountRepositoryImpl;
import ca.ulaval.glo4003.sulvlo.account.infra.memory.CredentialDaoImpl;
import ca.ulaval.glo4003.sulvlo.account.service.AccountCreationDto;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@InjectionFactory
public class AccountInfraInjectionFactory {
	@Component(uniqueName = "accounts")
	public List<Account> createAccountData(@Autowired(uniqueName = "customJacksonObjectMapper") ObjectMapper mapper) {
		AccountFactory accountFactory = new AccountFactory(new LoginTokenFactory());
		try (InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream("accounts.json")) {
			AccountCreationDto[] accountCreationDtos = mapper.readValue(in, AccountCreationDto[].class);
			return Arrays.stream(accountCreationDtos).map(accountFactory::createAccount).collect(Collectors.toList());
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	@Component(uniqueName = "accountRepository")
	public AccountRepository createAccountRepository(
			@Autowired(uniqueName = "credentialDtoDao") CredentialDtoDao credentialDtoDao,
			@Autowired(uniqueName = "identificationDtoDao") IdentificationDtoDao identificationDtoDao,
			@Autowired(uniqueName = "accounts") List<Account> accounts,
			@Autowired(uniqueName = "accountIdDtoDao") AccountIdDtoDao accountIdDtoDao) {
		AccountRepositoryImpl accountRepository = new AccountRepositoryImpl(credentialDtoDao, identificationDtoDao,
				new AccountMemoryAssembler(new LoginTokenFactory()), accountIdDtoDao);
		accounts.forEach(accountRepository::save);
		return accountRepository;
	}

	@Component(uniqueName = "credentialsInfraDtos")
	public List<CredentialsInfraDto> createCredentialsDto() {
		return new ArrayList<>();
	}

	@Component(uniqueName = "identificationInfraDtos")
	public List<IdentificationInfraDto> createIdentificationDto() {
		return new ArrayList<>();
	}

	@Component(uniqueName = "credentialDtoDao")
	public CredentialDtoDao createCredentialDao(
			@Autowired(uniqueName = "credentialsInfraDtos") List<CredentialsInfraDto> credentialsInfraDtos) {
		return new CredentialDaoImpl(credentialsInfraDtos);
	}

	@Component(uniqueName = "accountIdInfraDtos")
	public List<AccountIdInfraDto> createAccountIdInfraDtos() {
		return new ArrayList<>();
	}
}
