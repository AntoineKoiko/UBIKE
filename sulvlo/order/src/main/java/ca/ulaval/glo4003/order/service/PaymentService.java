package ca.ulaval.glo4003.order.service;

import ca.ulaval.glo4003.order.domain.PayableItem;


public interface PaymentService {

	void payFor(PayableItem payableItem, boolean payMinimum);
}
