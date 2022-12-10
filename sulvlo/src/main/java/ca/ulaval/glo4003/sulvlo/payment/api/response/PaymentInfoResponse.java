package ca.ulaval.glo4003.sulvlo.payment.api.response;

public class PaymentInfoResponse {

	private String paymentInfoNumber;

	private String expirationDate;

	private String lastCardNumber;

	public String getPaymentInfoNumber() {
		return paymentInfoNumber;
	}

	public void setPaymentInfoNumber(String paymentInfoNumber) {
		this.paymentInfoNumber = paymentInfoNumber;
	}

	public String getExpirationDate() {
		return expirationDate;
	}

	public void setExpirationDate(String expirationDate) {
		this.expirationDate = expirationDate;
	}

	public String getLastCardNumber() {
		return lastCardNumber;
	}

	public void setLastCardNumber(String lastCardNumber) {
		this.lastCardNumber = lastCardNumber;
	}
}
