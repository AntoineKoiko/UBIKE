package ca.ulaval.glo4003.payment.service;

import java.util.Date;

public record PaymentDataDto(
        String cardNumber,
        String cardCvc,
        Date cardExpiration
) {
}
