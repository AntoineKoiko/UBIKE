package ca.ulaval.glo4003.sulvlo.payment.domain;

import ca.ulaval.glo4003.sulvlo.payment.domain.billing.*;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Optional;
import java.util.UUID;

import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;

public class PaymentValidDataHelper {
	public static final Invoice INVOICE =
			new Invoice(LocalDate.now(), new Sum(new Dollar(0)), Optional.empty(), UUID.randomUUID().toString());

	public static final CreditCard CREDIT_CARD = new CreditCard("5298378387999261", "533", YearMonth.now());

	public static Invoice getInvoiceMock(boolean mustBePayed) {
		Invoice invoice = mock(Invoice.class);
		lenient().when(invoice.mustBePayed()).thenReturn(mustBePayed);
		return invoice;
	}

	public static PaymentInfo getPaymentInfo(Bank bank) {
		return new PaymentInfo(CREDIT_CARD, UUID.randomUUID().toString(), bank);
	}
}
