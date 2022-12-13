package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;

import java.time.LocalDate;
import java.util.Optional;

public class Invoice {
    private final LocalDate dueDate;
    private final Sum dueSum;
    private final Optional<PaymentInfo> paymentInfo;
    private final String invoiceNumber;

    public Invoice(LocalDate dueDate, Sum dueSum, Optional<PaymentInfo> paymentInfo, String invoiceNumber) {
        this.dueDate = dueDate;
        this.dueSum = dueSum;
        this.paymentInfo = paymentInfo;
        this.invoiceNumber = invoiceNumber;
    }

    public boolean mustBePayed() {
        return (LocalDate.now().isAfter(dueDate) || LocalDate.now().isEqual(dueDate)) && !dueSum.isZero();
    }

    public void pay() {
        if (paymentInfo.orElseThrow(() -> new NoPaymentInfoFound("Cannot pay if no payment info is saved"))
                .payFor(dueSum.getReminder())) {
            dueSum.withdraw(dueSum.getReminder());
        }
    }

    public Sum getDueSum() {
        return dueSum;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public Optional<PaymentInfo> getPaymentInfo() {
        return paymentInfo;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }
}
