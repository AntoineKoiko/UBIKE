package ca.ulaval.glo4003.sulvlo.trip.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;

public interface HistoryRepository {
	History findByAccountId(AccountId accountId);

	void update(History history, AccountId accountId);
}
