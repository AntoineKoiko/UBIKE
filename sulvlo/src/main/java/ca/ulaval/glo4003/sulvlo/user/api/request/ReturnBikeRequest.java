package ca.ulaval.glo4003.sulvlo.user.api.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class ReturnBikeRequest {
	@NotBlank
	private String stationName;
	@NotNull
	@Positive
	private Integer locationNumber;
	@NotBlank
	private String bikeSerialNumber;

	public String getStationName() {
		return stationName;
	}

	public void setStationName(String stationName) {
		this.stationName = stationName;
	}

	public Integer getLocationNumber() {
		return locationNumber;
	}

	public void setLocationNumber(Integer locationNumber) {
		this.locationNumber = locationNumber;
	}

	public String getBikeSerialNumber() {
		return bikeSerialNumber;
	}

	public void setBikeSerialNumber(String bikeSerialNumber) {
		this.bikeSerialNumber = bikeSerialNumber;
	}
}
