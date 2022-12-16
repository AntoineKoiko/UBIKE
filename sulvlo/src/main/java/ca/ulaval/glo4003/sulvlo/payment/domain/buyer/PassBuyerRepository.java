package ca.ulaval.glo4003.sulvlo.payment.domain.buyer;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;

public interface PassBuyerRepository {
	PassBuyer findByAccountId(AccountId accountId) throws InvalidCreditCardException;

	PassBuyer findByIdulAndPaymentInfoNumber(AccountId accountId, String paymentInfoNumber)
			throws InvalidCreditCardException;

	void save(PassBuyer passBuyer);

	void update(PassBuyer passBuyer);
}
