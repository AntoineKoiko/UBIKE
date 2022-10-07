package ca.ulaval.glo4003.payment.domain.info;

import ca.ulaval.glo4003.payment.domain.info.method.CreditCard;
import ca.ulaval.glo4003.user.domain.User;

public record PaymentInfo(
		User user,
		CreditCard creditCard, String paymentInfoNumber) {
}
