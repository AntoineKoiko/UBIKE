package ca.ulaval.glo4003.bike.domain.trip;

import ca.ulaval.glo4003.user.domain.User;

public interface TripRepository {
	void save(Trip trip);

	Trip currentTripForUser(User user);

	void update(Trip trip);
}
