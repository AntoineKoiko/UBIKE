package ca.ulaval.glo4003.payment.external;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.domain.Order;
import ca.ulaval.glo4003.payment.domain.Payment;
import ca.ulaval.glo4003.payment.domain.PaymentConsumer;

@Component(uniqueName = "paymentConsumer")
public class PaymentConsumerImpl implements PaymentConsumer {
	@Override
	public void charge(Payment payment, Order order) {
		order.pay(payment.getPrice());
	}
}
