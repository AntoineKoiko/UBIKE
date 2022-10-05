package ca.ulaval.glo4003.payment.service.dto;

import java.time.LocalDate;

public record CreditCardDto(String cardNumber, String cardCvc, LocalDate cardExpiration) {
}
