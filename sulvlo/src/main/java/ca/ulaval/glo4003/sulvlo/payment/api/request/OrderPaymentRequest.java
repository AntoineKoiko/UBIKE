package ca.ulaval.glo4003.sulvlo.payment.api.request;

import jakarta.validation.constraints.NotBlank;

public class OrderPaymentRequest {
	@NotBlank
	private String paymentInfoNumber;

	public String getPaymentInfoNumber() {
		return paymentInfoNumber;
	}

	public void setPaymentInfoNumber(String paymentInfoNumber) {
		this.paymentInfoNumber = paymentInfoNumber;
	}
}
