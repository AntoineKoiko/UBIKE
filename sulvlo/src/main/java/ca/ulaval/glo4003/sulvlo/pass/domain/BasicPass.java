package ca.ulaval.glo4003.sulvlo.pass.domain;


import ca.ulaval.glo4003.sulvlo.payment.domain.buyer.BuyablePass;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Dollar;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Invoice;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.InvoiceFactory;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.BillingType;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.Frequency;
import ca.ulaval.glo4003.sulvlo.term.domain.Term;

import java.util.List;
import java.util.concurrent.TimeUnit;

public class BasicPass implements Pass, BuyablePass {

    private static final float SECOND_ROUND_CEIL = 15f;
    private static final float PRICE_PER_MINUTES = 0.05f;
    private final Term term;
    private final Integer freeTimeDurationMinutes;
    private final Frequency frequency;
    private final BillingType billingType;
    private final InvoiceFactory invoiceFactory;
    private final List<Invoice> invoices;
    private final String passNumber;

    public BasicPass(Term term, Integer freeTimeDurationMinutes, Frequency frequency, BillingType billingType,
                     InvoiceFactory invoiceFactory, List<Invoice> invoices, String passNumber) {
        this.term = term;
        this.freeTimeDurationMinutes = freeTimeDurationMinutes;
        this.frequency = frequency;
        this.billingType = billingType;
        this.invoiceFactory = invoiceFactory;
        this.invoices = invoices;
        this.passNumber = passNumber;
    }

    @Override
    public boolean isValid() {
        return invoices.stream().noneMatch(Invoice::mustBePayed) && term.isActive();
    }

    public void use(PassUsageDto passUsageDto) {
        long totalExtraSeconds = TimeUnit.SECONDS.convert(passUsageDto.duration(), passUsageDto.timeUnit())
                - TimeUnit.SECONDS.convert(freeTimeDurationMinutes, TimeUnit.MINUTES);
        if (totalExtraSeconds > 0) {
            double extraSecondsRounded = SECOND_ROUND_CEIL * (Math.ceil(totalExtraSeconds / SECOND_ROUND_CEIL));
            double extraMinutes = Math.ceil(extraSecondsRounded / 60);
            Invoice newInvoice =
                    invoiceFactory.createInvoice(billingType, new Dollar((float) (extraMinutes * PRICE_PER_MINUTES)));
            invoices.add(newInvoice);
        }
    }

    @Override
    public String getPassNumber() {
        return passNumber;
    }

    @Override
    public void charge(Dollar price) {
        Invoice invoice = invoiceFactory.createInvoice(BillingType.AFTER_EACH_USE, price);
        invoice.pay();
        invoices.add(invoice);
    }
}
