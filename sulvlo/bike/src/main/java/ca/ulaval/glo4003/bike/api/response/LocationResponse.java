package ca.ulaval.glo4003.bike.api.response;

public class LocationResponse {
	private Boolean hasBike;
	private Integer number;

	public Boolean getHasBike() {
		return hasBike;
	}

	public void setHasBike(Boolean hasBike) {
		this.hasBike = hasBike;
	}

	public Integer getNumber() {
		return number;
	}

	public void setNumber(Integer number) {
		this.number = number;
	}
}
