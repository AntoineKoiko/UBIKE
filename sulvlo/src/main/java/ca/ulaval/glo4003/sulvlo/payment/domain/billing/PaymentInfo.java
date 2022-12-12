package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

public record PaymentInfo(CreditCard creditCard, String paymentInfoNumber, Bank bank) {
    public boolean payFor(Dollar dollar) {
        return bank.chargeCreditCardFor(dollar, creditCard);
    }
}
