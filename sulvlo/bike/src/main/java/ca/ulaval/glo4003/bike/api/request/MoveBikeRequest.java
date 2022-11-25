package ca.ulaval.glo4003.bike.api.request;

import java.util.List;

public class MoveBikeRequest {
	private String stationName;

	public String getStationName() {
		return stationName;
	}

	public void setStationName(String stationName) {
		this.stationName = stationName;
	}

	public List<Integer> getLocationNumbers() {
		return locationNumbers;
	}

	public void setLocationNumbers(List<Integer> locationNumbers) {
		this.locationNumbers = locationNumbers;
	}

	private List<Integer> locationNumbers
}
