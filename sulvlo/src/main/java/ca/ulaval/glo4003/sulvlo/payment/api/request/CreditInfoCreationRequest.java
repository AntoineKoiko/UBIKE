package ca.ulaval.glo4003.sulvlo.payment.api.request;


import jakarta.validation.constraints.NotBlank;

public class CreditInfoCreationRequest {
	@NotBlank
	private String cardNumber;
	@NotBlank
	private String cardCvc;
	@NotBlank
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
