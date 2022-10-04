package ca.ulaval.glo4003.payment.domain;

import java.time.LocalDate;
import java.util.UUID;

public record PaymentData(
        UUID id,
        String userID,
        String cardNumber,
        String cardCvc,
        LocalDate cardExpiration,
        boolean alreaddyFailed
) {
}
