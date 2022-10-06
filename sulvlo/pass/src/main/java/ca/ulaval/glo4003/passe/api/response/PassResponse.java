package ca.ulaval.glo4003.passe.api.response;

public class PassResponse {

	private Integer minutesDuration;

	private String Frequency;

	private String BillingType;

	private Boolean canBeUsed;
	private Float unpaidAmount;

	public Float getUnpaidAmount() {
		return unpaidAmount;
	}

	public void setUnpaidAmount(Float unpaidAmount) {
		this.unpaidAmount = unpaidAmount;
	}

	public Boolean getCanBeUsed() {
		return canBeUsed;
	}

	public void setCanBeUsed(Boolean canBeUsed) {
		this.canBeUsed = canBeUsed;
	}

	public Integer getMinutesDuration() {
		return minutesDuration;
	}

	public void setMinutesDuration(Integer minutesDuration) {
		this.minutesDuration = minutesDuration;
	}

	public String getFrequency() {
		return Frequency;
	}

	public void setFrequency(String frequency) {
		Frequency = frequency;
	}

	public String getBillingType() {
		return BillingType;
	}

	public void setBillingType(String billingType) {
		BillingType = billingType;
	}
}
