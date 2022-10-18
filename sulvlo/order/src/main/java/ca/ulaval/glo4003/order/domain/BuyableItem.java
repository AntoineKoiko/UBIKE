package ca.ulaval.glo4003.order.domain;

import ca.ulaval.glo4003.user.domain.User;

import java.util.List;

public abstract class BuyableItem implements PayableItem {
	protected final List<Invoice> invoices;
	private final User userOwner;

	protected BuyableItem(User userOwner, List<Invoice> invoices) {
		this.userOwner = userOwner;
		this.invoices = invoices;
	}

	@Override
	public User getPayee() {
		return userOwner;
	}

	public abstract boolean canBeUsed();
}
