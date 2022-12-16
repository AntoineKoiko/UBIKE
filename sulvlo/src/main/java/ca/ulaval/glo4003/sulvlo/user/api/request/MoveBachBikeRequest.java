package ca.ulaval.glo4003.sulvlo.user.api.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class MoveBachBikeRequest {
	@NotEmpty
	@NotNull
	private List<Integer> bikeLocationNumbers;
	@NotBlank
	private String stationName;

	public List<Integer> getBikeLocationNumbers() {
		return bikeLocationNumbers;
	}

	public void setBikeLocationNumbers(List<Integer> bikeLocationNumbers) {
		this.bikeLocationNumbers = bikeLocationNumbers;
	}

	public String getStationName() {
		return stationName;
	}

	public void setStationName(String stationName) {
		this.stationName = stationName;
	}
}
