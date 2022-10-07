package ca.ulaval.glo4003.payment.api.request;

import ca.ulaval.glo4003.cipher.domain.annotation.CipherString;

public class CreditInfoCreationRequest {
	@CipherString
	private String cardNumber;
	@CipherString
	private String cardCvc;
	@CipherString
	private String cardExpiration;


	public String getCardNumber() {
		return cardNumber;
	}

	public void setCardNumber(String cardNumber) {
		this.cardNumber = cardNumber;
	}

	public String getCardCvc() {
		return cardCvc;
	}

	public void setCardCvc(String cardCvc) {
		this.cardCvc = cardCvc;
	}

	public String getCardExpiration() {
		return cardExpiration;
	}

	public void setCardExpiration(String cardExpiration) {
		this.cardExpiration = cardExpiration;
	}
}
