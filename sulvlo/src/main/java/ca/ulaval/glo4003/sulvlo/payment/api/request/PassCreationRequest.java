package ca.ulaval.glo4003.sulvlo.payment.api.request;

import ca.ulaval.glo4003.sulvlo.pass.domain.params.BillingType;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.Frequency;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.PassTimeDuration;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PassCreationRequest {
	@NotBlank
	private String term;
	@NotNull
	private PassTimeDuration passTimeDuration;
	@NotNull
	private Frequency frequency;
	@NotNull
	private BillingType billingType;

	public String getTerm() {
		return term;
	}

	public void setTerm(String term) {
		this.term = term;
	}

	public PassTimeDuration getPassTimeDuration() {
		return passTimeDuration;
	}

	public void setPassTimeDuration(PassTimeDuration passTimeDuration) {
		this.passTimeDuration = passTimeDuration;
	}

	public Frequency getFrequency() {
		return frequency;
	}

	public void setFrequency(Frequency frequency) {
		this.frequency = frequency;
	}

	public BillingType getBillingType() {
		return billingType;
	}

	public void setBillingType(BillingType billingType) {
		this.billingType = billingType;
	}
}
