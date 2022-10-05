package ca.ulaval.glo4003.passe.service;

import ca.ulaval.glo4003.order.domain.BillingType;
import ca.ulaval.glo4003.order.service.dto.BuyableItemDto;
import ca.ulaval.glo4003.passe.domain.Frequency;
import ca.ulaval.glo4003.session.domain.Session;

public final class PassDto extends BuyableItemDto {
	private final Session session;
	private final Integer minutesDuration;
	private final Frequency frequency;
	private final BillingType billingType;

	public PassDto(String userId, Session session, Integer minutesDuration, Frequency frequency,
	               BillingType billingType) {
		super(userId);
		this.session = session;
		this.minutesDuration = minutesDuration;
		this.frequency = frequency;
		this.billingType = billingType;
	}


	public Session getSession() {
		return session;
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
}
