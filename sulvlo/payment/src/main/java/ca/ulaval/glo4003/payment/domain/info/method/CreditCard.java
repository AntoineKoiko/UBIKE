package ca.ulaval.glo4003.payment.domain.info.method;

import java.time.LocalDate;

public class CreditCard {
	private final String cardNumber;
	private final String cardCvc;
	private final LocalDate cardExpiration;

	public CreditCard(String cardNumber, String cardCvc, LocalDate cardExpiration) {
		this.cardNumber = cardNumber;
		this.cardCvc = cardCvc;
		this.cardExpiration = cardExpiration;
	}

	public String getCardNumber() {
		return cardNumber;
	}

	public String getCardCvc() {
		return cardCvc;
	}

	public LocalDate getCardExpiration() {
		return cardExpiration;
	}
}
