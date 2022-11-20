package ca.ulaval.glo4003.bike.service;

import ca.ulaval.glo4003.bike.domain.station.Station;
import ca.ulaval.glo4003.bike.domain.trip.Trip;
import ca.ulaval.glo4003.bike.domain.trip.TripRepository;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Component(uniqueName = "tripService")
public class TripService {
	private final TripRepository tripRepository;

	public TripService(@Autowired(uniqueName = "tripRepository") TripRepository tripRepository) {
		this.tripRepository = tripRepository;
	}

	public void createTrip(User user, Station fromStation) {
		tripRepository.save(new Trip(LocalDateTime.now(), user, fromStation));
	}

	public Trip findTrip(User user) {
		return tripRepository.currentTripForUser(user);
	}

	public List<Trip> fetchAllUserTrips(Idul userIDul) {
		return tripRepository.getUserTrips(userIDul);
	}

	public Integer getUserNumberTrips(Idul userIDul) {
		return tripRepository.getUserTrips(userIDul).size();
	}

	public long getTotalTripTime(Idul userIDul) {
		return tripRepository.getUserTrips(userIDul).stream()
				.mapToLong(o -> o.computeInteractionTime(ChronoUnit.SECONDS))
				.sum();
	}

	public double getAverageTripTime(Idul userIDul) {
		return tripRepository.getUserTrips(userIDul).stream()
				.mapToLong(o -> o.computeInteractionTime(ChronoUnit.SECONDS))
				.average().orElse(0);
	}

	public void updateTrip(User user, Station toStation) {
		Trip trip = tripRepository.currentTripForUser(user);
		trip.endNowAtStation(toStation);
		tripRepository.update(trip);
	}
}
