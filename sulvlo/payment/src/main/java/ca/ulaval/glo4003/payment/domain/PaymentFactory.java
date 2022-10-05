package ca.ulaval.glo4003.payment.domain;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.domain.Dollar;
import ca.ulaval.glo4003.order.domain.Order;
import ca.ulaval.glo4003.payment.domain.info.PaymentInfo;

@Component(uniqueName = "paymentFactory")
public class PaymentFactory {

	public Payment createPayment(Order order, PaymentInfo paymentInfo) {
		Dollar dollar = order.computePrice();
		return new Payment(order.getUser(), dollar, paymentInfo, order);
	}
}
