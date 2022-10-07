package ca.ulaval.glo4003.payment.domain.info.method;

public interface CreditCardValidator {
	boolean isValid(CreditCard creditCard);
}
