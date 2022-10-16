/**
 * 
 */
package ca.ulaval.glo4003.bike.api.request;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * @author Faustin
 *
 */
public class BikeLeaseRequest {	
	
	public String stationNumber;
	
	public String bikePosition;
	
	public String activationCode ;

	/**
	 * @return the stationNumber
	 */
	public String getStationNumber() {
		return stationNumber;
	}

	/**
	 * @param stationNumber the stationNumber to set
	 */
	public void setStationNumber(String stationNumber) {
		this.stationNumber = stationNumber;
	}

	/**
	 * @return the bikePosition
	 */
	public String getBikePosition() {
		return bikePosition;
	}

	/**
	 * @param bikePosition the bikePosition to set
	 */
	public void setBikePosition(String bikePosition) {
		this.bikePosition = bikePosition;
	}

	/**
	 * @return the userId
	 */
	public String getUserId() {
		return userId;
	}

	/**
	 * @param userId the userId to set
	 */
	public void setUserId(String userId) {
		this.userId = userId;
	}

	/**
	 * @return the activationCode
	 */
	public String getActivationCode() {
		return activationCode;
	}

	/**
	 * @param activationCode the activationCode to set
	 */
	public void setActivationCode(String activationCode) {
		this.activationCode = activationCode;
	}

}
