package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.ReceiptGenerator;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.BillingType;

import java.util.List;

public class BillingAccount {
    private final List<Invoice> invoices;
    private final Idul idul;
    private final InvoiceFactory invoiceFactory;
    private final ReceiptGenerator receiptGenerator;

    public BillingAccount(List<Invoice> invoices, Idul idul, InvoiceFactory invoiceFactory, ReceiptGenerator receiptGenerator) {
        this.invoices = invoices;
        this.idul = idul;
        this.invoiceFactory = invoiceFactory;
        this.receiptGenerator = receiptGenerator;
    }

    public boolean hasMustBePayedInvoices() {
        return invoices.stream().noneMatch(Invoice::mustBePayed);
    }

    public void addInvoice(BillingType billingType, Dollar dollar) {
        Invoice newInvoice = invoiceFactory.createInvoice(billingType, dollar);
        invoices.add(newInvoice);

        if (newInvoice.mustBePayed()) {
            Dollar price = newInvoice.getDueSum().getReminder();
            newInvoice.pay();
            receiptGenerator.generateReceiptDocument(idul, price);
        }
    }

    public void payFor(Dollar price) {
        Invoice invoice = invoiceFactory.createInvoice(BillingType.AFTER_EACH_USE, price);
        invoice.pay();
        receiptGenerator.generateReceiptDocument(idul, price);
        invoices.add(invoice);
    }

    public List<Invoice> getInvoices() {
        return invoices;
    }

    public Idul getIdul() {
        return idul;
    }
}
