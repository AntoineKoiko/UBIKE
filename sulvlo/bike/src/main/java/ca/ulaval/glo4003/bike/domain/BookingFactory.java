/**
 * 
 */
package ca.ulaval.glo4003.bike.domain;

import ca.ulaval.glo4003.bike.service.dto.BookingDto;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

/**
 * @author Faustin
 *
 */
@Component(uniqueName = "bookingFactory")
public class BookingFactory {

	public Booking createBooking(BookingDto bookingDto) {
		// TODO Auto-generated method stub
		Booking booking =new Booking(bookingDto.getStationNumber(),bookingDto.getUserId(),bookingDto.getActivationCode());
		
		return booking;
	}

}
