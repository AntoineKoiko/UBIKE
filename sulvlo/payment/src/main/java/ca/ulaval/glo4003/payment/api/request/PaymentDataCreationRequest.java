package ca.ulaval.glo4003.payment.api.request;

public class PaymentDataCreationRequest {
	private String cardNumber;
	private String cardCvc;
	private String cardExpiration;

	public PaymentDataCreationRequest(String cardNumber, String cardCvc, String cardExpiration) {
		this.cardNumber = cardNumber;
		this.cardCvc = cardCvc;
		this.cardExpiration = cardExpiration;
	}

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
