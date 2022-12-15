package ca.ulaval.glo4003.sulvlo.payment.infra;

public record PaymentInfoInfraDto(String accountUniqueId, CreditCardDto creditCardDto, String paymentInfoNumber) {
}
