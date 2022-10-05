package ca.ulaval.glo4003.passe.api.request;

import ca.ulaval.glo4003.order.api.request.BuyableItemRequest;
import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonTypeName("pass")
public class PassCreationRequest extends BuyableItemRequest {
	private String term;
	private Integer minutesDuration;
	private String frequency;
	private String billingType; //ex: après chaque voyage

	public String getTerm() {
		return term;
	}

	public void setTerm(String term) {
		this.term = term;
	}

	public Integer getMinutesDuration() {
		return minutesDuration;
	}

	public void setMinutesDuration(Integer minutesDuration) {
		this.minutesDuration = minutesDuration;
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
