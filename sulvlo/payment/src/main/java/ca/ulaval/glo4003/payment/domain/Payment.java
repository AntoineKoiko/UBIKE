package ca.ulaval.glo4003.payment.domain;

import java.util.Date;
import java.util.UUID;

public record Payment(
		UUID id,
		UUID userID,
		Float amount,
		String cardNumber,
		String cardCvc,
		Date cardExpiration
) {

}
