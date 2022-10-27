package ca.ulaval.glo4003.payment.domain;

import ca.ulaval.glo4003.order.domain.Dollar;
import ca.ulaval.glo4003.order.domain.PayableItem;
import ca.ulaval.glo4003.order.domain.Sum;
import ca.ulaval.glo4003.payment.domain.info.PaymentInfo;
import ca.ulaval.glo4003.user.domain.User;

public class Payment {
	private final User user;
	private final Dollar price;
	private final PaymentInfo paymentInfo;
	private final PayableItem payableItem;
	private boolean isPayed;

	public Payment(User user, Dollar price, PaymentInfo paymentInfo, PayableItem payableItem) {
		this.user = user;
		this.price = price;
		this.paymentInfo = paymentInfo;
		this.payableItem = payableItem;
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
		if (!isPayed && sum.greaterThanOrEqual(price)) {
			payableItem.pay(sum);
			isPayed = true;
		} else {
			throw new RuntimeException("Cannot pay payment with sum");
		}
	}
}
