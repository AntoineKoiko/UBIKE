package ca.ulaval.glo4003.order.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

@ExtendWith(MockitoExtension.class)
class InvoiceTest {

	Invoice invoice;

	@BeforeEach
	void createInvoice() {
		invoice = new Invoice(LocalDate.now(), new Sum(new Dollar(30.0f)));
	}

	@Test
	void givenInvoice_whenAskMustBePayed_ThenReturnTrue() {
		//Given
		//When
		Boolean ret = invoice.mustBePayed();
		//Then
		Assertions.assertTrue(ret);
	}

	@Test
	void givenInvoicePayed_whenAskMustBePayed_ThenReturnTrue() {
		//Given
		invoice.pay(new Sum(new Dollar(30.0f)));
		//When
		Boolean ret = invoice.mustBePayed();
		//Then
		Assertions.assertFalse(ret);
	}

	@Test
	void givenPayAPart_whenGetReminder_ReminderIsCorrect() {
		//Given
		invoice.pay(new Sum(new Dollar(15.0f)));
		//When
		Dollar dollar = invoice.getReminderToPay();
		//Then
		Assertions.assertEquals(dollar.getCan(), 15.0f);
	}

}