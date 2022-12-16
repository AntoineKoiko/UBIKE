package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import static ca.ulaval.glo4003.sulvlo.payment.domain.PaymentValidDataHelper.getPaymentInfo;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InvoiceTest {
	private final String ANY_INVOICE_NUMBER = UUID.randomUUID().toString();
	@Mock
	private Bank bank;

	private Sum anySum;

	@BeforeEach
	void setUp() {
		anySum = new Sum(new Dollar(15));
	}

	@Test
	void givenInvoiceWithNoPaymentInfo_whenPay_thenNoPaymentInfoFound() {
		//given
		Invoice invoice = new Invoice(LocalDate.now(), anySum, Optional.empty(), ANY_INVOICE_NUMBER);
		//when
		Executable pay = invoice::pay;
		//then
		Assertions.assertThrows(NoPaymentInfoFound.class, pay);
	}

	@Test
	void givenInvoiceWithPaymentInfoThatAcceptPayments_whenPay_thenDueSumIsPayed() throws NoPaymentInfoFound {
		//given
		when(bank.chargeCreditCardFor(any(), any())).thenReturn(true);
		Invoice invoice =
				new Invoice(LocalDate.now(), anySum, Optional.of(getPaymentInfo(bank)), ANY_INVOICE_NUMBER);
		//when
		invoice.pay();
		//then
		Assertions.assertTrue(anySum.isZero());
	}

	@Test
	void givenInvoiceWithDueSum_whenMustBePayed_thenInvoiceMustBePayed() {
		//given
		Invoice invoice =
				new Invoice(LocalDate.now(), anySum, Optional.empty(), ANY_INVOICE_NUMBER);
		//when
		boolean mustBePayed = invoice.mustBePayed();
		//then
		Assertions.assertTrue(mustBePayed);
	}

	@Test
	void givenPayedInvoice_whenMustBePayed_thenInvoiceMustNotBePayed() throws NoPaymentInfoFound {
		//given
		when(bank.chargeCreditCardFor(any(), any())).thenReturn(true);
		Invoice invoice =
				new Invoice(LocalDate.now(), anySum, Optional.of(getPaymentInfo(bank)), ANY_INVOICE_NUMBER);
		invoice.pay();
		//when
		boolean mustBePayed = invoice.mustBePayed();
		//then
		Assertions.assertFalse(mustBePayed);
	}
}