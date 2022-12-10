package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

public interface Bank {
    boolean chargeCreditCardFor(Dollar dollar, CreditCard creditCard);
}
