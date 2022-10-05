package ca.ulaval.glo4003.passe.service;

import ca.ulaval.glo4003.order.domain.BillingType;
import ca.ulaval.glo4003.passe.domain.Frequency;
import ca.ulaval.glo4003.session.domain.Session;

public final class PasseDto {
	private final Session session;
	private final Integer minutesDuration;
	private final Frequency frequency;
	private final BillingType billingType;

	public PasseDto(Session session, Integer minutesDuration, Frequency frequency, BillingType billingType) {
		this.session = session;
		this.minutesDuration = minutesDuration;
		this.frequency = frequency;
		this.billingType = billingType;
	}

}
