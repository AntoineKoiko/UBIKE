package ca.ulaval.glo4003.bike.domain.pass;

import ca.ulaval.glo4003.bike.domain.trip.Trip;
import ca.ulaval.glo4003.order.domain.BuyableItem;
import ca.ulaval.glo4003.order.domain.Invoice;
import ca.ulaval.glo4003.user.domain.User;

import java.util.List;

public abstract class Pass extends BuyableItem {


	protected Pass(User userOwner, List<Invoice> invoices) {
		super(userOwner, invoices);
	}

	public abstract void use(Trip trip);
}
