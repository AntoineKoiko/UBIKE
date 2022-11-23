package ca.ulaval.glo4003.bike.domain.pass;


import ca.ulaval.glo4003.bike.domain.trip.Trip;
import ca.ulaval.glo4003.order.domain.BillingType;
import ca.ulaval.glo4003.order.domain.Dollar;
import ca.ulaval.glo4003.order.domain.Invoice;
import ca.ulaval.glo4003.order.domain.Sum;
import ca.ulaval.glo4003.term.domain.Term;
import ca.ulaval.glo4003.user.domain.User;

import java.time.temporal.ChronoUnit;
import java.util.List;

public class ClientPass extends Pass {

	private static final float SECOND_ROUND_CEIL = 15f;
	private static final float PRICE_PER_MINUTES = 0.05f;
	private final Term term;
	private final Integer minutesDuration;
	private final Frequency frequency;
	private final BillingType billingType;
	private final InvoiceFactory invoiceFactory;

	public ClientPass(User userOwner, Term term, Integer minutesDuration, Frequency frequency,
	                  BillingType billingType, List<Invoice> invoices, InvoiceFactory invoiceFactory) {
		super(userOwner, invoices);
		this.term = term;
		this.minutesDuration = minutesDuration;
		this.frequency = frequency;
		this.billingType = billingType;
		this.invoiceFactory = invoiceFactory;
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
	public boolean canBeUsed() {
		return invoices.stream().noneMatch(Invoice::mustBePayed) && term.isActive();
	}

	@Override
	public void pay(Sum sum) {
		invoices.stream().filter(Invoice::mustBePayed).forEach(invoice -> invoice.pay(sum)); //prio mustbePayed
		invoices.stream().filter(invoice -> !invoice.mustBePayed())
				.forEach(invoice -> invoice.pay(sum)); //todo order invoice by priority
	}

	@Override
	public Dollar computePrice() {
		return invoices.stream().map(Invoice::getReminderToPay)
				.reduce(new Dollar(0), Dollar::plus);
	}

	@Override
	public Dollar computeMinimumPrice() {
		return invoices.stream().filter(Invoice::mustBePayed).map(Invoice::getReminderToPay)
				.reduce(new Dollar(0), Dollar::plus);
	}

	public void use(Trip trip) {
		long totalExtraSeconds = trip.computeInteractionTime(ChronoUnit.SECONDS) - (minutesDuration * 60);
		if (totalExtraSeconds > 0) {
			double extraSecondsRounded = SECOND_ROUND_CEIL * (Math.ceil(totalExtraSeconds / SECOND_ROUND_CEIL));
			double extraMinutes = Math.ceil(extraSecondsRounded / 60);
			Invoice newInvoice =
					invoiceFactory.createInvoice(billingType, new Dollar((float) (extraMinutes * PRICE_PER_MINUTES)));
			invoices.add(newInvoice);
		}
	}
}