package ca.ulaval.glo4003.bike.domain.trip;

import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;

import java.util.List;

public interface TripRepository {
	void save(Trip trip);

	Trip currentTripForUser(User user);

	List<Trip> getUserTrips(Idul userIDul);

	void update(Trip trip);
}
