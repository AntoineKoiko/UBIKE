package ca.ulaval.glo4003.sulvlo.account.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;

import java.util.List;

public interface CredentialDtoDao {
	CredentialsInfraDto findByAccountId(AccountId accountId);

	void save(CredentialsInfraDto credentialsInfraDto);

	void update(CredentialsInfraDto credentialsInfraDto);

	List<CredentialsInfraDto> findAll();
}
