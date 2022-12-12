package ca.ulaval.glo4003.sulvlo.payment.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

public record PaymentInfoInfraDto(Idul idul, CreditCardDto creditCardDto, String paymentInfoNumber) {
}
