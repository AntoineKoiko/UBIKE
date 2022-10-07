package ca.ulaval.glo4003.payment.domain;

import ca.ulaval.glo4003.order.domain.Dollar;
import ca.ulaval.glo4003.order.domain.Order;
import ca.ulaval.glo4003.order.domain.Sum;
import ca.ulaval.glo4003.payment.domain.info.PaymentInfo;
import ca.ulaval.glo4003.user.domain.User;

public final class Payment {
	private final User user;
	private final Dollar price;
	private final PaymentInfo paymentInfo;
	private final Order order;
	private boolean isPayed;

	public Payment(User user, Dollar price, PaymentInfo paymentInfo, Order order) {
		this.user = user;
		this.price = price;
		this.paymentInfo = paymentInfo;
		this.order = order;
		isPayed = false;
	}

	public User getUser() {
		return user;
	}

	public Dollar getPrice() {
		return price;
	}

	public PaymentInfo getPaymentInfo() {
		return paymentInfo;
	}

	public Boolean isPayed() {
		return isPayed;
	}

	public void pay(Sum sum) {
		if (!isPayed || sum.greaterThan(price)) {
			order.pay(sum);
			isPayed = true;
		} else {
			throw new RuntimeException("Cannot pay payment with sum");
		}
	}
}
