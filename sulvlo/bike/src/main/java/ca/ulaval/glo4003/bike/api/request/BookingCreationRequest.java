/**
 * 
 */
package ca.ulaval.glo4003.bike.api.request;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * @author Faustin
 *
 */
public class BookingCreationRequest {
	
	@JsonProperty("stationNumber")
	public String stationNumber;
	@JsonProperty("bikePosition")
	public String bikePosition;
	@JsonProperty("userId ")
	public String userId ;
	@JsonProperty("activationCode ")
	public String activationCode ;

}
