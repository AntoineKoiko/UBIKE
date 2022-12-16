package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.ReceiptGenerator;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.BillingType;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.getAccountId;
import static ca.ulaval.glo4003.sulvlo.payment.domain.PaymentValidDataHelper.getInvoiceMock;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BillingAccountTest {
	private List<Invoice> invoices;
	@Mock
	private InvoiceFactory invoiceFactory;
	@Mock
	private ReceiptGenerator receiptGenerator;

	private BillingAccount billingAccount;

	@BeforeEach
	void setUp() {
		invoices = new ArrayList<>();
		billingAccount = new BillingAccount(invoices, getAccountId(), invoiceFactory, receiptGenerator);
	}

	@Test
	void givenInvoicesMustBePayed_whenHasMustBePayedInvoices_thenBillingAccountMustBePayed() {
		//given
		Invoice invoice = mock(Invoice.class);
		when(invoice.mustBePayed()).thenReturn(true);
		invoices.add(invoice);
		//when
		boolean hasMustBePayedInvoices = billingAccount.hasMustBePayedInvoices();
		//then
		Assertions.assertTrue(hasMustBePayedInvoices);
	}

	@Test
	void givenInvoicesMustNotBePayed_whenHasMustBePayedInvoices_thenBillingAccountMustNotBePayed() {
		//given
		Invoice invoice = mock(Invoice.class);
		when(invoice.mustBePayed()).thenReturn(false);
		invoices.add(invoice);
		//when
		boolean hasMustBePayedInvoices = billingAccount.hasMustBePayedInvoices();
		//then
		Assertions.assertFalse(hasMustBePayedInvoices);
	}

	@Test
	void givenAmountToPay_whenPayFor_thenInvoiceIsAdded() throws NoPaymentInfoFound {
		//given
		Dollar amount = new Dollar(100);
		mockInvoiceFactory(amount);
		//when
		billingAccount.payFor(amount);
		//then
		Assertions.assertEquals(1, invoices.size());
	}

	private Invoice mockInvoiceFactory(Dollar amount) {
		Invoice invoice = getInvoiceMock(true);
		when(invoiceFactory.createInvoice(BillingType.AFTER_EACH_USE, amount)).thenReturn(invoice);
		return invoice;
	}

	@Test
	void givenAmountToPay_whenPayFor_thenInvoicePayedIsAdded() throws NoPaymentInfoFound {
		//given
		Dollar amount = new Dollar(100);
		Invoice invoice = mockInvoiceFactory(amount);
		//when
		billingAccount.payFor(amount);
		//then
		verify(invoice).pay();
	}

	@Test
	void givenAmountToPay_whenPayFor_thenInvoiceReceiptIsGenerated() throws NoPaymentInfoFound {
		//given
		Dollar amount = new Dollar(100);
		mockInvoiceFactory(amount);
		//when
		billingAccount.payFor(amount);
		//then
		verify(receiptGenerator).generateReceiptDocument(getAccountId(), amount);
	}
}