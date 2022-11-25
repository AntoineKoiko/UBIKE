package ca.ulaval.glo4003.bike.api.request;

import java.util.Map;

public class ReturnBikesRequest {
	private String stationName;
	private Map<Integer, String> bikeIdsByEmplacement;

	public String getStationName() {
		return stationName;
	}

	public void setStationName(String stationName) {
		this.stationName = stationName;
	}

	public Map<Integer, String> getBikeIdsByEmplacement() {
		return bikeIdsByEmplacement;
	}

	public void setBikeIdsByEmplacement(Map<Integer, String> bikeIdsByEmplacement) {
		this.bikeIdsByEmplacement = bikeIdsByEmplacement;
	}
}
