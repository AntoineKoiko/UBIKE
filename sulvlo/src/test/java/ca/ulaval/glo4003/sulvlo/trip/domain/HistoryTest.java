package ca.ulaval.glo4003.sulvlo.trip.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class HistoryTest {
	private final List<Trip> trips = new ArrayList<>();
	private final String bikeSerialNumber = "7777";
	private final String fromStation = "AAA";
	private final  String toStation="BBBB";


	@Mock
	private TripFactory tripFactory;

	private Reason reason;

	@Test
	void givenTrip_whenAddingTrip_thenTripIsAddedtoTripList() {

		Trip trip = tripFactory.createTrip(bikeSerialNumber, fromStation, reason);
		trips.add(trip);
		assertEquals(1, trips.size());
	}
	@Test
	void giventripId_whenFindingTYrip_thenReturntrip() {
		//given
		String tripId="12A";
		History history=new History(trips, tripFactory);
		Trip trip=history.findTripById(tripId);
		assertNotNull(trip);
		
	}
	
}
