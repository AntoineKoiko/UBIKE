package ca.ulaval.glo4003.bike.api.request;

import ca.ulaval.glo4003.order.api.request.BuyableItemRequest;
import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonTypeName("pass")
public class PassCreationRequest extends BuyableItemRequest {
	private String term;
	private String passTimeDuration;
	private String frequency;
	private String billingType; //ex: après chaque voyage

	public String getPassTimeDuration() {
		return passTimeDuration;
	}

	public void setPassTimeDuration(String passTimeDuration) {
		this.passTimeDuration = passTimeDuration;
	}

	public String getTerm() {
		return term;
	}

	public void setTerm(String term) {
		this.term = term;
	}

	public String getFrequency() {
		return frequency;
	}

	public void setFrequency(String frequency) {
		this.frequency = frequency;
	}

	public String getBillingType() {
		return billingType;
	}

	public void setBillingType(String billingType) {
		this.billingType = billingType;
	}
}
