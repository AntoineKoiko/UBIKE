package ca.ulaval.glo4003.bike.domain.pass;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.domain.BillingType;
import ca.ulaval.glo4003.order.domain.Dollar;
import ca.ulaval.glo4003.order.domain.Invoice;
import ca.ulaval.glo4003.order.domain.Sum;

import java.time.LocalDate;

@Component(uniqueName = "invoiceFactory")
public class InvoiceFactory {
	public Invoice createNowInvoiceAt(Dollar dollar) {
		return new Invoice(LocalDate.now(), new Sum(dollar));
	}

	public Invoice createInvoice(BillingType billingType, Dollar dollar) {
		if (billingType.equals(BillingType.AFTER_EACH_MONTH)) {
			return new Invoice(LocalDate.now(), new Sum(dollar));
		} else if (billingType.equals(BillingType.AFTER_EACH_USE)) {
			LocalDate now = LocalDate.now();
			return new Invoice(now.withDayOfMonth(now.getMonth().length(now.isLeapYear())), new Sum(dollar));
		} else {
			throw new RuntimeException();
		}
	}
}
