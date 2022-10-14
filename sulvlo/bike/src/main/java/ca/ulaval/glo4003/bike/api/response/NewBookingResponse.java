package ca.ulaval.glo4003.bike.api.response;

import ca.ulaval.glo4003.order.api.response.NewOrderResponse;

public class NewBookingResponse {	
	
	
	private String stationNumber;
	private String userId;
	private String activationCode;
	/**
	 * @param stationNumber
	 * @param userId
	 * @param activationCode
	 */
	public NewBookingResponse(String stationNumber, String userId, String activationCode) {
		this.stationNumber = stationNumber;
		this.userId = userId;
		this.activationCode = activationCode;
	}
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
