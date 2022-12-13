package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import ca.ulaval.glo4003.sulvlo.pass.domain.params.BillingType;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

public class InvoiceFactory {
    private final Optional<PaymentInfo> paymentInfo;

    public InvoiceFactory(Optional<PaymentInfo> paymentInfo) {
        this.paymentInfo = paymentInfo;
    }

    public Invoice createInvoice(BillingType billingType, Dollar dollar) {
        if (billingType.equals(BillingType.AFTER_EACH_USE)) {

            return new Invoice(LocalDate.now(), new Sum(dollar), paymentInfo,
                    UUID.randomUUID().toString());

        } else if (billingType.equals(BillingType.AFTER_EACH_MONTH)) {

            LocalDate now = LocalDate.now();
            return new Invoice(now.withDayOfMonth(now.getMonth().length(now.isLeapYear())), new Sum(dollar),
                    paymentInfo, UUID.randomUUID().toString());

        } else {
            throw new RuntimeException();
        }
    }
}
