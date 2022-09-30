package ca.ulaval.glo4003.payment.domain;

import java.util.Date;
import java.util.UUID;

public record PaymentData(
        UUID id,
        String cardNumber,
        String cardCvc,
        Date cardExpiration
) {
}
