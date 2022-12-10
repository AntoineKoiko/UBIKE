package ca.ulaval.glo4003.sulvlo.payment.domain.billing;


import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

public record PaymentInfo(Idul idul, CreditCard creditCard, String paymentInfoNumber, Bank bank) {
	public boolean payFor(Dollar dollar){
		return bank.chargeCreditCardFor(dollar, creditCard);
	}
}
