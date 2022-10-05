package ca.ulaval.glo4003.passe.api.request;

import ca.ulaval.glo4003.order.api.request.BuyableItemRequest;

public class PassCreationRequest extends BuyableItemRequest {
	private String session;
	private Integer minutesDuration;
	private String frequency;
	private String billingType; //ex: après chaque voyage

	public String getSession() {
		return session;
	}

	public void setSession(String session) {
		this.session = session;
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
