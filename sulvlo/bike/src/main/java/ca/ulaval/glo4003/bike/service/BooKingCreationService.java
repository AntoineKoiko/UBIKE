/**
 * 
 */
package ca.ulaval.glo4003.bike.service;

import ca.ulaval.glo4003.bike.domain.Booking;
import ca.ulaval.glo4003.bike.domain.BookingFactory;
import ca.ulaval.glo4003.bike.domain.BookingRepository;
import ca.ulaval.glo4003.bike.service.dto.BookingDto;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

/**
 * @author Faustin
 *
 */
@Component(uniqueName ="booKingCreationService")
public class BooKingCreationService {
	
	private final BookingFactory bookingFactory;
	private final BookingRepository bookingRepository;
	//private final UserService userService;
	/**
	 * @param orderFactory
	 * @param orderRepository
	 */
	public BooKingCreationService(@Autowired(uniqueName = "bookingFactory") BookingFactory bookingFactory,
			@Autowired(uniqueName = "bookingRepository") BookingRepository bookingRepository
           
           ) {
		this.bookingFactory = bookingFactory;
		this.bookingRepository = bookingRepository;
	}
	public Booking createNewBooking(BookingDto bookingDto) {
		Booking  booking = bookingFactory.createBooking (bookingDto);
		bookingRepository.save(booking);
		return booking;
	}

}
