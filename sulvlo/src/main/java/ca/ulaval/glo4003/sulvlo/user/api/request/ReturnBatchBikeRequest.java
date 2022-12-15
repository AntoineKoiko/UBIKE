package ca.ulaval.glo4003.sulvlo.user.api.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Map;

public class ReturnBatchBikeRequest {
	@NotEmpty
	@NotNull
	private Map<String, Integer> locationNumberByBikeSerialNumbers;
	@NotBlank
	private String toStationName;

	public Map<String, Integer> getLocationNumberByBikeSerialNumbers() {
		return locationNumberByBikeSerialNumbers;
	}

	public void setLocationNumberByBikeSerialNumbers(Map<String, Integer> locationNumberByBikeSerialNumbers) {
		this.locationNumberByBikeSerialNumbers = locationNumberByBikeSerialNumbers;
	}

	public String getToStationName() {
		return toStationName;
	}

	public void setToStationName(String toStationName) {
		this.toStationName = toStationName;
	}
}
