package ca.ulaval.glo4003.payment.domain;

import ca.ulaval.glo4003.order.domain.Order;

public interface PaymentConsumer {
	void charge(Payment payment, Order order);
}
