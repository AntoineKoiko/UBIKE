/**
 *
 */
package ca.ulaval.glo4003.bike.api.request;

public class BikeLeaseRequest {

	private String stationName;

	private Integer bikePosition;

	private String activationCode;

	public String getStationName() {
		return stationName;
	}

	public Integer getBikePosition() {
		return bikePosition;
	}

	public void setBikePosition(Integer bikePosition) {
		this.bikePosition = bikePosition;
	}

	public String getActivationCode() {
		return activationCode;
	}

	public void setActivationCode(String activationCode) {
		this.activationCode = activationCode;
	}
}
