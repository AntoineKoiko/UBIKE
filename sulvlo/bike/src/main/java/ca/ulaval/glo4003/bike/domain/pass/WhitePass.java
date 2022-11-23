package ca.ulaval.glo4003.bike.domain.pass;

import ca.ulaval.glo4003.bike.domain.trip.Trip;
import ca.ulaval.glo4003.order.domain.Dollar;
import ca.ulaval.glo4003.order.domain.Invoice;
import ca.ulaval.glo4003.order.domain.Sum;
import ca.ulaval.glo4003.user.domain.User;

import java.util.List;

public class WhitePass extends Pass {

	public WhitePass(User userOwner,
	                 List<Invoice> invoices) {
		super(userOwner, invoices);
	}

	@Override
	public boolean canBeUsed() {
		return true;
	}

	@Override
	public void pay(Sum sum) {
		throw new RuntimeException("not impl"); //todo fix this smell
	}

	@Override
	public Dollar computePrice() {
		return new Dollar(0);
	}

	@Override
	public Dollar computeMinimumPrice() {
		return new Dollar(0);
	}

	@Override
	public void use(Trip trip) {
		//todo fix this smell
	}
}
