package ca.ulaval.glo4003.bike.service.dto;

import ca.ulaval.glo4003.bike.domain.pass.Frequency;
import ca.ulaval.glo4003.bike.domain.pass.PassTimeDuration;
import ca.ulaval.glo4003.order.domain.BillingType;
import ca.ulaval.glo4003.order.service.dto.BuyableItemDto;
import ca.ulaval.glo4003.term.domain.Term;
import ca.ulaval.glo4003.user.domain.Idul;

public final class PassDto extends BuyableItemDto {
	private final Term term;
	private final PassTimeDuration passTimeDuration;
	private final Frequency frequency;
	private final BillingType billingType;

	public PassDto(Idul idul, Term term, PassTimeDuration passTimeDuration, Frequency frequency,
	               BillingType billingType) {
		super(idul);
		this.term = term;
		this.passTimeDuration = passTimeDuration;
		this.frequency = frequency;
		this.billingType = billingType;
	}

	public PassTimeDuration getPassTimeDuration() {
		return passTimeDuration;
	}

	public Term getSession() {
		return term;
	}

	public Frequency getFrequency() {
		return frequency;
	}

	public BillingType getBillingType() {
		return billingType;
	}
}
