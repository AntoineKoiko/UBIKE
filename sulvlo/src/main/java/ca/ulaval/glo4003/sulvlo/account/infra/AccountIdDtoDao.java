package ca.ulaval.glo4003.sulvlo.account.infra;

import java.util.Optional;

public interface AccountIdDtoDao {
	void save(AccountIdInfraDto accountIdInfraDto);

	Optional<AccountIdInfraDto> findByUniqueAccountId(String uniqueAccountId);

	void update(AccountIdInfraDto toAccountIdDto);
}
