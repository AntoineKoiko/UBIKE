package ca.ulaval.glo4003.bike.api.response;

public class PassResponse {

	private Integer minutesDuration;

	private String frequency;

	private String billingType;

	private Boolean canBeUsed;
	private Float unpaidAmount;
	private String term;
	private String validtyStart;
	private String validyEnd;

	public String getValidtyStart() {
		return validtyStart;
	}

	public void setValidtyStart(String validtyStart) {
		this.validtyStart = validtyStart;
	}

	public String getValidyEnd() {
		return validyEnd;
	}

	public void setValidyEnd(String validyEnd) {
		this.validyEnd = validyEnd;
	}

	public String getTerm() {
		return term;
	}

	public void setTerm(String term) {
		this.term = term;
	}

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
