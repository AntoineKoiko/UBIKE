package ca.ulaval.glo4003.payment.external;

import ca.ulaval.glo4003.payment.domain.info.method.CreditCard;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CreditCardValidatorImplTest {

	private CreditCardValidatorImpl creditCardValidator;

	@Mock
	private CreditCard creditCard;

	@BeforeEach
	void createCreditCardValidator() {
		creditCardValidator = new CreditCardValidatorImpl();
	}

	@Test
	void givenValidCard_whenIsValid_returnTrue() {
		//Given
		Boolean isValid;
		// When
		isValid = creditCardValidator.isValid(creditCard);
		//Then
		Assertions.assertTrue(isValid);
	}
}