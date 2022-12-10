package ca.ulaval.glo4003.sulvlo.payment.service.dto;

import java.time.YearMonth;

public record CreditCardDto(String cardNumber, String cardCvc, YearMonth cardExpiration) {
}
