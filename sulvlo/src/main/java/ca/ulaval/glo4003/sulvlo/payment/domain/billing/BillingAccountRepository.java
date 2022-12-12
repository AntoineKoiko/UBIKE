package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

public interface BillingAccountRepository {

    BillingAccount findByIdulWithPaymentInfoNumber(Idul idul, String paymentInfoNumber);

    BillingAccount findAnyByIdul(Idul idul);

    void update(BillingAccount billingAccount);
}
