package ca.ulaval.glo4003.payment.service;

import java.util.Date;
import java.util.UUID;

public record PaymentDataDto(
        UUID userID,
        String cardNumber,
        String cardCvc,
        Date cardExpiration
) {
}
