package ca.ulaval.glo4003.order.domain;

import ca.ulaval.glo4003.user.domain.User;

public interface PayableItem {
	void pay(Sum sum);

	Dollar computePrice();

	Dollar computeMinimumPrice();

	User getPayee();
}
