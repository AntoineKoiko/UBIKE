package ca.ulaval.glo4003.passe.domain;


import ca.ulaval.glo4003.order.domain.BillingType;
import ca.ulaval.glo4003.order.domain.BuyableItem;
import ca.ulaval.glo4003.order.domain.Price;
import ca.ulaval.glo4003.session.domain.Session;
import ca.ulaval.glo4003.user.domain.User;

public class Pass extends BuyableItem {
	private final Session session;
	private final Integer minutesDuration;
	private final Frequency frequency;
	private final BillingType billingType;
	private Price unPaidedAmount;

	public Pass(User userOwner, Session session, Integer minutesDuration, Frequency frequency,
	            BillingType billingType, Price initialPrice) {
		super(userOwner);
		this.session = session;
		this.minutesDuration = minutesDuration;
		this.frequency = frequency;
		this.billingType = billingType;
		this.unPaidedAmount = initialPrice;
	}

	@Override
	public Price computePrice() {
		return unPaidedAmount;
	}

	@Override
	public void payFor(Price price) {
		price.floorMinus(unPaidedAmount);
		unPaidedAmount = unPaidedAmount.minus(price);
	}

	@Override
	public boolean canBeUsed() {
		return unPaidedAmount.isZero() && session.isActive();
	}
}