package ca.ulaval.glo4003.sulvlo.pass.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;


public interface PassWalletRepository {
	PassWallet findByAccountId(AccountId accountId);

	void update(PassWallet passWallet);
}
