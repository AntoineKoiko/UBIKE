package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.ReceiptGenerator;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.BillingType;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;

import java.util.List;

public class BillingAccount {
	private final List<Invoice> invoices;
	private final AccountId accountId;
	private final InvoiceFactory invoiceFactory;
	private final ReceiptGenerator receiptGenerator;

	public BillingAccount(List<Invoice> invoices, AccountId accountId, InvoiceFactory invoiceFactory,
	                      ReceiptGenerator receiptGenerator) {
		this.invoices = invoices;
		this.accountId = accountId;
		this.invoiceFactory = invoiceFactory;
		this.receiptGenerator = receiptGenerator;
	}

	public boolean hasMustBePayedInvoices() {
		return invoices.stream().anyMatch(Invoice::mustBePayed);
	}

	public void addInvoice(BillingType billingType, Dollar dollar) throws NoPaymentInfoFound {
		Invoice newInvoice = invoiceFactory.createInvoice(billingType, dollar);
		invoices.add(newInvoice);

		if (newInvoice.mustBePayed()) {
			Dollar price = newInvoice.getDueSum().getReminder();
			newInvoice.pay();
			receiptGenerator.generateReceiptDocument(accountId, price);
		}
	}

	public void payFor(Dollar price) throws NoPaymentInfoFound {
		Invoice invoice = invoiceFactory.createInvoice(BillingType.AFTER_EACH_USE, price);
		invoice.pay();
		receiptGenerator.generateReceiptDocument(accountId, price);
		invoices.add(invoice);
	}

	public List<Invoice> getInvoices() {
		return invoices;
	}

	public AccountId getAccountId() {
		return accountId;
	}
}
