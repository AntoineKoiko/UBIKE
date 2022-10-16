/**
 * 
 */
package ca.ulaval.glo4003.bike.domain;

import ca.ulaval.glo4003.locator.domain.annotation.Component;

/**
 * @author Faustin
 *
 */
@Component(uniqueName ="bookingRepository")
public class  BookingRepository {
	public void save(Booking booking) {
		
		System.out.println("KKKK");
	}

}
