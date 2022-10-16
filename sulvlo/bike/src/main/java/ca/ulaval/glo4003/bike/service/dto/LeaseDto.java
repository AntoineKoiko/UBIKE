/**
 * 
 */
package ca.ulaval.glo4003.bike.service.dto;

/**
 * @author Faustin
 *
 */
public class LeaseDto {
	
	//Enlver le userId=> variable  a considerer :locationNumber,activation code
	
	private String stationNumber;
	private String locationNumber;
	private String activationCode;	
	
	/**
	 * @param stationNumber
	 * @param locationNumber
	 * @param activationCode
	 */
	public LeaseDto(String stationNumber, String locationNumber, String activationCode) {
		this.stationNumber = stationNumber;
		this.locationNumber = locationNumber;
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
	 * @return the locationNumber
	 */
	public String getLocationNumber() {
		return locationNumber;
	}
	/**
	 * @param locationNumber the locationNumber to set
	 */
	public void setLocationNumber(String locationNumber) {
		this.locationNumber = locationNumber;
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
