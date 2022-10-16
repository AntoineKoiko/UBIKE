/**
 * 
 */
package ca.ulaval.glo4003.bike.api;

import ca.ulaval.glo4003.bike.service.dto.LeaseDto;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

/**
 * @author Faustin
 *
 */
@Component(uniqueName = "bikeAssembler")
public class BikeAssembler {


	public LeaseDto toDto(BikeLeaseRequest request) {
		//to do 
		
		//validation when variables  are  null cfr userAssembler validation,insert dans le bookingTO 
		
		 LeaseDto leaseDto = new LeaseDto(request.stationNumber, request.userId, request.activationCode);
		 
			return leaseDto;
	}
}
