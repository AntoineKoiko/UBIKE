package ca.ulaval.glo4003.order.service;

import ca.ulaval.glo4003.order.domain.Order;

public interface PaymentService {
	void payFor(Order order);
}
