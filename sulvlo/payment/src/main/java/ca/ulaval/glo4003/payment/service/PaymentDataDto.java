package ca.ulaval.glo4003.payment.service;

import java.time.LocalDate;

public record PaymentDataDto(
        String userID,
        String cardNumber,
        String cardCvc,
        LocalDate cardExpiration
) {
}
