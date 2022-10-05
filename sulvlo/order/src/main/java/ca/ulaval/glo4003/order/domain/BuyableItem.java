package ca.ulaval.glo4003.order.domain;

import ca.ulaval.glo4003.user.domain.User;

public abstract class BuyableItem {
	private final User userOwner;

	protected BuyableItem(User userOwner) {
		this.userOwner = userOwner;
	}

	public User getUserOwner() {
		return userOwner;
	}

	public abstract Price computePrice();

	public abstract void payFor(Price price);

	public abstract boolean canBeUsed();
}
