package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;

public interface BillingAccountRepository {

	BillingAccount findByAccountIdWithPaymentInfoNumber(AccountId accountId, String paymentInfoNumber);

	BillingAccount findAnyByAccountId(AccountId accountId);

	void update(BillingAccount billingAccount);
}
