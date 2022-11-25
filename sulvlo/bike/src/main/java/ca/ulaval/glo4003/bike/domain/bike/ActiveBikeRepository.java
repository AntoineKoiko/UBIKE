package ca.ulaval.glo4003.bike.domain.bike;

import ca.ulaval.glo4003.user.domain.User;

public interface ActiveBikeRepository {

	void save(Bike bike);

	boolean contains(Bike bike);

	Bike findActiveBikeForUser(User user);

	void remove(Bike returningBike);

	Bike findById(String id);
}
