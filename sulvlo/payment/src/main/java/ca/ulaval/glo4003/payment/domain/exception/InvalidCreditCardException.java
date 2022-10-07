package ca.ulaval.glo4003.payment.domain.exception;

import ca.ulaval.glo4003.payment.domain.info.method.CreditCard;

public class InvalidCreditCardException extends RuntimeException {
	public InvalidCreditCardException(CreditCard creditCard) {
		super(String.format("Invalid credit card: %s", creditCard.getLastCardNumber()));
	}
}
