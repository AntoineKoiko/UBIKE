package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.payment.service.dto.CreditCardDto;

import java.util.UUID;


public class PaymentInfoFactory {
	private final CreditCardValidator creditCardValidator;
	private final Bank bank;

	public PaymentInfoFactory(CreditCardValidator creditCardValidator,
	                          Bank bank) {
		this.creditCardValidator = creditCardValidator;
		this.bank = bank;
	}

	public PaymentInfo createCreditCardPaymentInfo(CreditCardDto creditCardDto) throws InvalidCreditCardException {
		CreditCard creditCard =
				new CreditCard(creditCardDto.cardNumber(), creditCardDto.cardCvc(), creditCardDto.cardExpiration());

		if (!creditCardValidator.isValid(creditCard)) {
			throw new InvalidCreditCardException(creditCard);
		}

		return new PaymentInfo(creditCard, UUID.randomUUID().toString(), bank);
	}
}
