package ca.ulaval.glo4003.bike.domain.pass;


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
	private Dollar unPaidAmount;

	public Pass(User userOwner, Term term, Integer minutesDuration, Frequency frequency,
	            BillingType billingType, Dollar initialDollar) {
		super(userOwner);
		this.term = term;
		this.minutesDuration = minutesDuration;
		this.frequency = frequency;
		this.billingType = billingType;
		this.unPaidAmount = initialDollar;
	}

	public Term getTerm() {
		return term;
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
		return unPaidAmount;
	}

	@Override
	public void payFor(Sum sum) {
		unPaidAmount = sum.withdraw(unPaidAmount);
	}

	@Override
	public boolean canBeUsed() {
		return unPaidAmount.isZero() && term.isActive();
	}

	public void useMinutes(long minutes) {
		//todo faire une logique pour garder la passe valide malgré des frais SAUF a la fin du mois. Aujouter un BillingType de Month. Possiblement impl une stragegy pour la canBeUsed() OU avoir une
		//classe par BillingType
	}
}