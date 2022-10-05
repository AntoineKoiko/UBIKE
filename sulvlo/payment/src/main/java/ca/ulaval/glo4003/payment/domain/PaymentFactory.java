package ca.ulaval.glo4003.payment.domain;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.order.domain.Order;
import ca.ulaval.glo4003.order.domain.Price;
import ca.ulaval.glo4003.payment.domain.info.PaymentInfo;

public class PaymentFactory {
	private final PaymentConsumer paymentConsumer;

	public PaymentFactory(@Autowired(uniqueName = "paymentConsumer") PaymentConsumer paymentConsumer) {
		this.paymentConsumer = paymentConsumer;
	}

	public Payment createPayment(Order order, PaymentInfo paymentInfo) {
		Price price = order.computePrice();
		Payment payment = new Payment(order.getUser(), price, paymentInfo);
		paymentConsumer.charge(payment, order);
	}
}
