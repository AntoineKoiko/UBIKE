package ca.ulaval.glo4003.bike.domain.trip;

import ca.ulaval.glo4003.bike.domain.station.Station;
import ca.ulaval.glo4003.user.domain.Identification;
import ca.ulaval.glo4003.user.domain.LoginInfo;
import ca.ulaval.glo4003.user.domain.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

@ExtendWith(MockitoExtension.class)
class TripTest {

	@Test
	void givenTrip_whenEndNowAtStation_thenTripHasEnd() {
		//given
		Trip trip = new Trip(LocalDateTime.now(),
				new User(Mockito.mock(LoginInfo.class), Mockito.mock(Identification.class)), Mockito.mock(
				Station.class));
		//when
		trip.endNowAtStation(Mockito.mock(Station.class));
		//then
		Assertions.assertTrue(trip.hasEnd());
	}
}