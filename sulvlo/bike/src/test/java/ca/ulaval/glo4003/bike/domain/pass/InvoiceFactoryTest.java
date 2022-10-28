package ca.ulaval.glo4003.bike.domain.pass;

import ca.ulaval.glo4003.order.domain.BillingType;
import ca.ulaval.glo4003.order.domain.Dollar;
import ca.ulaval.glo4003.order.domain.Invoice;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class InvoiceFactoryTest {
	private final Dollar anyDollar = new Dollar(0);
	@InjectMocks
	private InvoiceFactory invoiceFactory;

	@Test
	void givenBillingTypeAfterEachUse_whenCreateInvoice_thenMustBePayedNow() {
		//given
		//when
		Invoice invoice = invoiceFactory.createInvoice(BillingType.AFTER_EACH_USE, anyDollar);
		//then
		Assertions.assertTrue(invoice.mustBePayed());
	}


	@Test
	void givenBillingTypeAfterEachMonth_whenCreateInvoice_thenMustNotBePayedNow() {
		//given
		//when
		Invoice invoice = invoiceFactory.createInvoice(BillingType.AFTER_EACH_MONTH, anyDollar);
		//then
		Assertions.assertFalse(invoice.mustBePayed());
	}
}