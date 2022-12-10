package ca.ulaval.glo4003.sulvlo.payment.api.request;

public class OrderPaymentRequest {
	private String paymentInfoNumber;
	public String getPaymentInfoNumber() {
		return paymentInfoNumber;
	}

	public void setPaymentInfoNumber(String paymentInfoNumber) {
		this.paymentInfoNumber = paymentInfoNumber;
	}
}
