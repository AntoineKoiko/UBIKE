package ca.ulaval.glo4003.payment.api.request;

public class OrderPaymentRequest {
	private String orderNumber;
	private String paymentInfoNumber;

	public String getOrderNumber() {
		return orderNumber;
	}

	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}

	public String getPaymentInfoNumber() {
		return paymentInfoNumber;
	}

	public void setPaymentInfoNumber(String paymentInfoNumber) {
		this.paymentInfoNumber = paymentInfoNumber;
	}
}
