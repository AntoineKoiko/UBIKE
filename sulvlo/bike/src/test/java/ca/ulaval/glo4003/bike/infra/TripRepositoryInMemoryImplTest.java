package ca.ulaval.glo4003.bike.infra;

import ca.ulaval.glo4003.bike.domain.trip.Trip;
import ca.ulaval.glo4003.bike.domain.trip.TripRepository;
import ca.ulaval.glo4003.user.domain.Identification;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.LoginInfo;
import ca.ulaval.glo4003.user.domain.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class TripRepositoryInMemoryImplTest {
	private TripRepository tripRepository;
	private List<Trip> trips;

	@BeforeEach
	void givenTripRepository() {
		trips = new ArrayList<>();
		tripRepository = new TripRepositoryInMemoryImpl(trips);
	}

	@Test
	void givenAnyTrip_whenSave_thenTripIsAdded() {
		//given
		Trip trip = Mockito.mock(Trip.class);
		//when
		tripRepository.save(trip);
		//then
		Assertions.assertTrue(trips.contains(trip));
	}

	@Test
	void givenTripWithUser_whenCurrentTripForUser_thenTripForUser() {
		//given
		Trip trip = Mockito.mock(Trip.class);
		User user = mockUser();
		Mockito.when(trip.getUser()).thenReturn(user);
		trips.add(trip);
		//when
		Trip foundTrip = tripRepository.currentTripForUser(user);
		//then
		Assertions.assertEquals(trip, foundTrip);
	}

	private User mockUser() {
		Identification identification = Mockito.mock(Identification.class);
		Mockito.when(identification.getIDUL()).thenReturn(new Idul("SEBEV"));
		return new User(Mockito.mock(LoginInfo.class), identification);
	}

	@Test
	void givenEndedTripWithUser_whenGetUserTrips_thenUserTripsr() {
		//given
		Trip trip = Mockito.mock(Trip.class);
		User user = mockUser();
		Mockito.when(trip.hasEnd()).thenReturn(true);
		Mockito.when(trip.getUser()).thenReturn(user);
		trips.add(trip);
		//when
		List<Trip> foundTrips = tripRepository.getUserTrips(user.identification().getIDUL());
		//then
		Assertions.assertEquals(1, foundTrips.size());
		Assertions.assertTrue(foundTrips.contains(trip));
	}

	@Test
	void givenNonEndedTripWithUser_whenGetUserTrips_thenUserTripsr() {
		//given
		Trip trip = Mockito.mock(Trip.class);
		User user = mockUser();
		Mockito.when(trip.hasEnd()).thenReturn(false);
		trips.add(trip);
		//when
		List<Trip> foundTrips = tripRepository.getUserTrips(user.identification().getIDUL());
		//then
		Assertions.assertEquals(0, foundTrips.size());
	}
}