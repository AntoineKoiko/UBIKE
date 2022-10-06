package ca.ulaval.glo4003.passe.domain;


import ca.ulaval.glo4003.order.domain.BillingType;
import ca.ulaval.glo4003.order.domain.BuyableItem;
import ca.ulaval.glo4003.order.domain.Dollar;
import ca.ulaval.glo4003.order.domain.Sum;
import ca.ulaval.glo4003.term.domain.Term;
import ca.ulaval.glo4003.user.domain.User;

public class Pass extends BuyableItem {
	private final Term term;
	private final Integer minutesDuration;
	private final Frequency frequency;
	private final BillingType billingType;
	private Dollar unPaidedAmount;

	public Pass(User userOwner, Term term, Integer minutesDuration, Frequency frequency,
	            BillingType billingType, Dollar initialDollar) {
		super(userOwner);
		this.term = term;
		this.minutesDuration = minutesDuration;
		this.frequency = frequency;
		this.billingType = billingType;
		this.unPaidedAmount = initialDollar;
	}

	public Integer getMinutesDuration() {
		return minutesDuration;
	}

	public Frequency getFrequency() {
		return frequency;
	}

	public BillingType getBillingType() {
		return billingType;
	}

	@Override
	public Dollar computePrice() {
		return unPaidedAmount;
	}

	@Override
	public void payFor(Sum sum) {
		unPaidedAmount = sum.withdraw(unPaidedAmount);
	}

	@Override
	public boolean canBeUsed() {
		return unPaidedAmount.isZero() && term.isActive();
	}
}