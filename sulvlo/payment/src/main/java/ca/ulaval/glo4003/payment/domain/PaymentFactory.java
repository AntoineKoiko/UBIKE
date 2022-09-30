package ca.ulaval.glo4003.payment.domain;

import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.payment.service.PaymentDto;

import java.util.UUID;

@Component(uniqueName = "paymentFactory")
public class PaymentFactory {
	public Payment create(PaymentDto paymentDto) {
		return new Payment(
				UUID.randomUUID(),
				paymentDto.userID(),
				paymentDto.amount(),
				paymentDto.cardNumber(),
				paymentDto.cardCvc(),
				paymentDto.cardExpiration()
		);
	}
}
