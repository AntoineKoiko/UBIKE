package ca.ulaval.glo4003.payment.external;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.payment.domain.info.method.CreditCard;
import ca.ulaval.glo4003.payment.domain.info.method.CreditCardValidator;

@Component(uniqueName = "creditCardValidator")
public class CreditCardValidatorImpl implements CreditCardValidator {
	@Override
	public boolean isValid(CreditCard creditCard) {
		return true;
	}
}
