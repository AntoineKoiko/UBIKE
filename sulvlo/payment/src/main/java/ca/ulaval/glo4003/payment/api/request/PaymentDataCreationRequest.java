package ca.ulaval.glo4003.payment.api.request;

import java.util.Date;

public record PaymentDataCreationRequest(
        String cardNumber,
        String cardCvc,
        String cardExpiration
) {
}
