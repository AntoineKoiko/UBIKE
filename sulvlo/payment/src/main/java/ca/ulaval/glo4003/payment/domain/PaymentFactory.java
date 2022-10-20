package ca.ulaval.glo4003.payment.domain;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.domain.PayableItem;
import ca.ulaval.glo4003.payment.domain.info.PaymentInfo;

@Component(uniqueName = "paymentFactory")
public class PaymentFactory {

	public Payment createPayment(PayableItem payableItem, PaymentInfo paymentInfo, boolean payMinimum) {
		if (payMinimum) {
			return new Payment(payableItem.getPayee(), payableItem.computeMinimumPrice(), paymentInfo, payableItem);
		} else {
			return new Payment(payableItem.getPayee(), payableItem.computePrice(), paymentInfo, payableItem);
		}
	}
}
