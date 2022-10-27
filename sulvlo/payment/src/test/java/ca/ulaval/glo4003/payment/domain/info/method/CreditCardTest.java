package ca.ulaval.glo4003.payment.domain.info.method;

import ca.ulaval.glo4003.payment.PaymentHelper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.junit.jupiter.MockitoExtension;

import java.security.InvalidParameterException;
import java.time.YearMonth;

@ExtendWith(MockitoExtension.class)
class CreditCardTest {

	private YearMonth yearMonth = PaymentHelper.createYearMonth();

	@Test
	void givenWrongNumber_whenCreateCard_ThrowInvalidParameterException() {
		//Given
		String wrongNumber = "544444a444b44123";
		//When
		Executable createCardExec = () -> new CreditCard("5444444444444123", wrongNumber, yearMonth);
		//Then
		Assertions.assertThrows(InvalidParameterException.class, createCardExec);
	}

	@Test
	void givenWrongCvc_whenCreateCard_ThrowInvalidParameterException() {
		//Given
		String wrongCvc = "10a";
		//When
		Executable createCardExec = () -> new CreditCard("5444444444444123", wrongCvc, yearMonth);
		//Then
		Assertions.assertThrows(InvalidParameterException.class, createCardExec);
	}

	@Test
	void givenRightData_whenCreateCard_cardIsCreated() {
		//Given
		String cvc = "101";
		String cardNumber = "5444444444444123";
		//When
		CreditCard creditCard = new CreditCard(cardNumber, cvc, yearMonth);
		//Then
		Assertions.assertNotNull(creditCard);
	}

	@Test
	void givenCreditCard_whenGetLastNumber_ReturnLastNumber() {
		//Given
		String cvc = "101";
		String cardNumber = "5444444444444123";
		//When
		CreditCard creditCard = new CreditCard(cardNumber, cvc, yearMonth);
		//Then
		Assertions.assertEquals(creditCard.getLastCardNumber(), "****-****-****-4123");
	}
}