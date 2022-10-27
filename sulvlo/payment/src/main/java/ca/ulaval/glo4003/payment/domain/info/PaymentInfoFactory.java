package ca.ulaval.glo4003.payment.domain.info;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.payment.domain.info.method.CreditCard;
import ca.ulaval.glo4003.payment.domain.info.method.CreditCardValidator;
import ca.ulaval.glo4003.payment.service.dto.CreditCardDto;
import ca.ulaval.glo4003.user.domain.User;

import java.util.UUID;

@Component(uniqueName = "paymentInfoFactory")
public class PaymentInfoFactory {
	private final CreditCardValidator creditCardValidator;

	public PaymentInfoFactory(@Autowired(uniqueName = "creditCardValidator") CreditCardValidator creditCardValidator) {
		this.creditCardValidator = creditCardValidator;
	}

	public PaymentInfo createCreditCardPaymentInfo(User user, CreditCardDto creditCardDto) {
		CreditCard creditCard =
				new CreditCard(creditCardDto.cardNumber(), creditCardDto.cardCvc(), creditCardDto.cardExpiration());
		if (!creditCardValidator.isValid(creditCard)) {
			throw new InvalidCreditCardException(creditCard);
		}
		return new PaymentInfo(user, creditCard, UUID.randomUUID().toString());
	}
}
