package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import ca.ulaval.glo4003.sulvlo.pass.domain.params.BillingType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

@ExtendWith(MockitoExtension.class)
class InvoiceFactoryTest {
	private final Dollar anyDollar = new Dollar(2);
	@InjectMocks
	private InvoiceFactory invoiceFactory;

	@Test
	void givenBillingAfterEachUse_whenCreateInvoice_thenInvoiceMustBePayed() {
		//given
		BillingType afterEachUse = BillingType.AFTER_EACH_USE;
		//when
		Invoice invoice = invoiceFactory.createInvoice(afterEachUse, anyDollar);
		//then
		Assertions.assertTrue(invoice.mustBePayed());
	}

	@Test
	void givenBillingAfterEachMonth_whenCreateInvoice_thenInvoiceMustBePayedAtEndOfMonth() {
		//given
		BillingType afterEachMonth = BillingType.AFTER_EACH_MONTH;
		//when
		Invoice invoice = invoiceFactory.createInvoice(afterEachMonth, anyDollar);
		//then
		LocalDate now = LocalDate.now();
		Assertions.assertEquals(now.withDayOfMonth(now.getMonth().length(now.isLeapYear())), invoice.getDueDate());
	}
}