package ca.ulaval.glo4003.bike.infra;

import ca.ulaval.glo4003.bike.domain.trip.Trip;
import ca.ulaval.glo4003.bike.domain.trip.TripRepository;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;

import java.util.List;

@Component(uniqueName = "tripRepository")
public class TripRepositoryInMemoryImpl implements TripRepository {
	private final List<Trip> trips;

	public TripRepositoryInMemoryImpl(@Autowired(uniqueName = "trips") List<Trip> trips) {
		this.trips = trips;
	}

	@Override
	public void save(Trip trip) {
		trips.add(trip);
	}

	@Override
	public Trip currentTripForUser(User user) {
		return trips.stream().filter(trip -> !trip.hasEnd())
				.filter(trip -> trip.getUser().identification().getIDUL().equals(user.identification().getIDUL()))
				.findFirst()
				.orElseThrow(() -> new RuntimeException("no current trip for user"));
	}

	@Override
	public List<Trip> getUserTrips(Idul userIDul) {
		return trips.stream().filter(trip -> trip.hasEnd())
				.filter(trip -> trip.getUser().identification().getIDUL().equals(userIDul))
				.toList();
	}

	@Override
	public void update(Trip trip) {
		//no need to impl, in memory
	}
}
