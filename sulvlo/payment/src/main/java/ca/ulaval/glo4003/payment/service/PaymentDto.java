package ca.ulaval.glo4003.payment.service;

import java.util.Date;
import java.util.UUID;

public record PaymentDto(
        UUID userID,
        Float amount,
        String cardNumber,
        String cardCvc,
        Date cardExpiration
) {
}
