package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.junit.jupiter.MockitoExtension;

import java.security.InvalidParameterException;
import java.time.YearMonth;

@ExtendWith(MockitoExtension.class)
class CreditCardTest {
	private final YearMonth yearMonth = YearMonth.now().plusYears(2);

	@Test
	void givenWrongNumber_whenCreateCard_thenThrowInvalidParameterException() {
		//Given
		String wrongNumber = "544444a444b44123";
		//When
		Executable createCardExec = () -> new CreditCard("5444444444444123", wrongNumber, yearMonth);
		//Then
		Assertions.assertThrows(InvalidParameterException.class, createCardExec);
	}

	@Test
	void givenWrongCvc_whenCreateCard_thenThrowInvalidParameterException() {
		//Given
		String wrongCvc = "10a";
		//When
		Executable createCardExec = () -> new CreditCard("5444444444444123", wrongCvc, yearMonth);
		//Then
		Assertions.assertThrows(InvalidParameterException.class, createCardExec);
	}

	@Test
	void givenRightData_whenCreateCard_thencardIsCreated() throws InvalidCreditCardException {
		//Given
		String cvc = "101";
		String cardNumber = "5444444444444123";
		//When
		CreditCard creditCard = new CreditCard(cardNumber, cvc, yearMonth);
		//Then
		Assertions.assertNotNull(creditCard);
	}

	@Test
	void givenCreditCard_whenGetLastNumber_thenReturnLastNumber() throws InvalidCreditCardException {
		//Given
		String cvc = "101";
		String cardNumber = "5444444444444123";
		//When
		CreditCard creditCard = new CreditCard(cardNumber, cvc, yearMonth);
		//Then
		Assertions.assertEquals("****-****-****-4123", creditCard.getLastCardNumber());
	}
}