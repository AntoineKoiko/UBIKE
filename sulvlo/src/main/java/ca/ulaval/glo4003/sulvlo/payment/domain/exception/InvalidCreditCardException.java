package ca.ulaval.glo4003.sulvlo.payment.domain.exception;


import ca.ulaval.glo4003.sulvlo.payment.domain.billing.CreditCard;

public class InvalidCreditCardException extends Exception {
	public InvalidCreditCardException(CreditCard creditCard) {
		super(String.format("Invalid credit card: %s", creditCard.getLastCardNumber()));
	}

	public InvalidCreditCardException(String message) {
		super(message);
	}
}
