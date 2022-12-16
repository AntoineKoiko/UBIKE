package ca.ulaval.glo4003.sulvlo.account.domain;

import java.util.Optional;

public interface AccountRepository {
	Optional<Account> findByAccountId(AccountId accountId) throws AccountException;

	void save(Account account) throws AccountException;

	void update(Account account);
}
