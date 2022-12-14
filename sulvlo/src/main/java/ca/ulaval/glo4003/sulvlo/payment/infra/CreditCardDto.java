package ca.ulaval.glo4003.sulvlo.payment.infra;

import java.time.YearMonth;

public record CreditCardDto(String cardNumber, String cardCvc, YearMonth cardExpiration) {
}
