package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;

public interface BillingAccountRepository {

	BillingAccount findByAccountIdWithPaymentInfoNumber(AccountId accountId, String paymentInfoNumber)
			throws InvalidCreditCardException;

	BillingAccount findAnyByAccountId(AccountId accountId) throws InvalidCreditCardException;

	void update(BillingAccount billingAccount);
}
