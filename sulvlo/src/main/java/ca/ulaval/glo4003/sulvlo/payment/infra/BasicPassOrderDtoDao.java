package ca.ulaval.glo4003.sulvlo.payment.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;

import java.util.List;

public interface BasicPassOrderDtoDao {
	List<BasicPassOrderInfraDto> findByAccountIdUniqueId(AccountId accountId);

	void save(List<BasicPassOrderInfraDto> basicPassOrderInfraDtos);

	void update(List<BasicPassOrderInfraDto> basicPassOrderInfraDtos);
}
