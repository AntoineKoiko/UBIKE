package ca.ulaval.glo4003.sulvlo.account.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;

import java.util.List;

public interface IdentificationDtoDao {
	IdentificationInfraDto findByAccountId(AccountId accountId);

	void save(IdentificationInfraDto identificationInfraDto);

	List<IdentificationInfraDto> findAll();

	void update(IdentificationInfraDto identificationInfraDto);
}
