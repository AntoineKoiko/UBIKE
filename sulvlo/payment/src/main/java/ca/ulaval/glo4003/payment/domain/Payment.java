package ca.ulaval.glo4003.payment.domain;

import ca.ulaval.glo4003.order.domain.Price;
import ca.ulaval.glo4003.payment.domain.info.PaymentInfo;
import ca.ulaval.glo4003.user.domain.User;

public final class Payment {
	private final User user;
	private final Price price;
	private final PaymentInfo paymentInfo;
	private Boolean isPayed;

	public Payment(User user, Price price, PaymentInfo paymentInfo) {
		this.user = user;
		this.price = price;
		this.paymentInfo = paymentInfo;
		isPayed = false;
	}

	public User getUser() {
		return user;
	}

	public Price getPrice() {
		return price;
	}

	public PaymentInfo getPaymentInfo() {
		return paymentInfo;
	}

	public Boolean isPayed() {
		return isPayed;
	}

	public void pay() {
		isPayed = true;
	}
}
