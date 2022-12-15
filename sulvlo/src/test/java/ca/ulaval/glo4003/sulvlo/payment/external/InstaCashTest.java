package ca.ulaval.glo4003.sulvlo.payment.external;

import ca.ulaval.glo4003.sulvlo.payment.domain.billing.CreditCard;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Dollar;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class InstaCashTest {
	@InjectMocks
	private InstaCash instaCash;
	@Mock
	private CreditCard creditCard;


	@Test
	void givenAnyCreditCard_whenIsValid_thenAlwaysValid() {
		//given
		//when
		boolean isValid = instaCash.isValid(creditCard);
		//then
		Assertions.assertTrue(isValid);
	}

	@Test
	void givenAnyCreditCardAndAnyAmount_whenChargeCreditCardFor_thenAlwaysChargedForAmount() {
		//given
		Dollar amount = new Dollar(9999);
		//when
		boolean isCharged = instaCash.chargeCreditCardFor(amount, creditCard);
		//then
		Assertions.assertTrue(isCharged);
	}
}