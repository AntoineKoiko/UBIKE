package ca.ulaval.glo4003.sulvlo.account.infra.memory;

import ca.ulaval.glo4003.sulvlo.account.domain.Account;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.domain.Credentials;
import ca.ulaval.glo4003.sulvlo.account.domain.LoginTokenFactory;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Identification;
import ca.ulaval.glo4003.sulvlo.account.infra.AccountIdInfraDto;
import ca.ulaval.glo4003.sulvlo.account.infra.CredentialsInfraDto;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationInfraDto;


public class AccountMemoryAssembler {
	private final LoginTokenFactory loginTokenFactory;

	public AccountMemoryAssembler(LoginTokenFactory loginTokenFactory) {
		this.loginTokenFactory = loginTokenFactory;
	}

	public IdentificationInfraDto toIdentificationDto(Account account) {
		Identification identification = account.getIdentification();

		return new IdentificationInfraDto(identification.getFirstName(), identification.getLastName(),
				identification.getGender(), identification.getContactInfo(), identification.getIdul(),
				identification.getRole(), identification.getBirthDate(), account.getAccountId());
	}

	public CredentialsInfraDto toCredentialDto(Account account) {
		Credentials credentials = account.getCredentials();

		return new CredentialsInfraDto(account.getAccountId(), credentials.getPassword(),
				credentials.getEmail(), credentials.getActiveToken());
	}

	public Account toAccount(IdentificationInfraDto identificationInfraDto, CredentialsInfraDto credentialsInfraDto,
	                         AccountIdInfraDto accountIdInfraDto) {
		return new Account(getIdentification(identificationInfraDto), getCredentials(credentialsInfraDto),
				new AccountId(accountIdInfraDto.uniqueAccountId(), accountIdInfraDto.idul()));
	}

	private Identification getIdentification(IdentificationInfraDto dto) {
		return new Identification(dto.firstName(), dto.lastName(), dto.birthDate(), dto.gender(), dto.idul(),
				dto.contactInfo(), dto.role());
	}

	private Credentials getCredentials(CredentialsInfraDto credentialsInfraDto) {
		return new Credentials(credentialsInfraDto.password(), credentialsInfraDto.email(), loginTokenFactory,
				credentialsInfraDto.token());
	}

	public AccountIdInfraDto toAccountIdDto(AccountId accountId) {
		return new AccountIdInfraDto(accountId.getUniqueId(), accountId.getIdul());
	}
}
