package ca.ulaval.glo4003.sulvlo.account.domain;

import java.util.Optional;

public interface AccountRepository {
	Optional<Account> findByAccountId(AccountId accountId);

	void save(Account account);

	void update(Account account);
}
