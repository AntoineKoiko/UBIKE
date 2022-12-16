package ca.ulaval.glo4003.sulvlo.pass.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;


public interface PassWalletRepository {
	PassWallet findByAccountId(AccountId accountId) throws InvalidCreditCardException;

	void update(PassWallet passWallet);
}
