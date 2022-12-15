package ca.ulaval.glo4003.sulvlo.payment.domain.buyer;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;

public interface PassBuyerRepository {
	PassBuyer findByAccountId(AccountId accountId);

	PassBuyer findByIdulAndPaymentInfoNumber(AccountId accountId, String paymentInfoNumber);

	void save(PassBuyer passBuyer);

	void update(PassBuyer passBuyer);
}
