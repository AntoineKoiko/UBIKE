package ca.ulaval.glo4003.sulvlo.pass.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;

import java.util.List;

public interface PassDao {
	List<BasicPassInfraDto> findBasicPassByAccoundUniqueId(AccountId accountId);

	List<WhitePassInfraDto> findWhitePassByAccountUniqueId(AccountId accountId);

	void update(BasicPassInfraDto basicPassInfraDto);

	void update(WhitePassInfraDto whitePassInfraDto);
}
