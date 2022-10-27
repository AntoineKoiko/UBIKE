package ca.ulaval.glo4003.bike.api.response;

import java.util.List;

public class StationResponse {
	private String location;
	private String name;
	private Integer capacity;
	private List<LocationResponse> bikeLocationDesc;

	public List<LocationResponse> getBikeLocationDesc() {
		return bikeLocationDesc;
	}

	public void setBikeLocationDesc(List<LocationResponse> bikeLocationDesc) {
		this.bikeLocationDesc = bikeLocationDesc;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getCapacity() {
		return capacity;
	}

	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}
}
