/**
 * 
 */
package ca.ulaval.glo4003.bike.api;

import ca.ulaval.glo4003.bike.api.request.BookingCreationRequest;
import ca.ulaval.glo4003.bike.api.response.NewBookingResponse;
import ca.ulaval.glo4003.bike.domain.Booking;
import ca.ulaval.glo4003.bike.dto.BikeLeaseDto;
import ca.ulaval.glo4003.bike.service.dto.BookingDto;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

/**
 * @author Faustin
 *
 */
@Component(uniqueName = "bikeAssembler")
public class BikeAssembler {
	private String stationNumber=null;
	private String activationCode=null;
	private String userId;

	/**
	 * 
	 */
	
	public BikeAssembler() {
		// TODO Auto-generated constructor stub
	}

	public BikeLeaseDto convertRequestToDto(BikeLeaseRequest request) {
		 BikeLeaseDto bikeLeaseDto = new BikeLeaseDto(request.stationNumber, request.userId, request.activationCode);
		 
		return bikeLeaseDto;
		
	}

	public NewBookingResponse toResponse(Booking booking) {
		stationNumber=booking.getStationNumber();
		userId=booking.getUserId();
		activationCode=booking.getActivationCode();
				
		NewBookingResponse bookingResponse = new NewBookingResponse(stationNumber, userId, activationCode);
		
		return bookingResponse;
	}

	public BookingDto toDto(BookingCreationRequest request) {
		 BookingDto bookingDto = new BookingDto(request.stationNumber, request.userId, request.activationCode);
		 
			return bookingDto;
	}
}
