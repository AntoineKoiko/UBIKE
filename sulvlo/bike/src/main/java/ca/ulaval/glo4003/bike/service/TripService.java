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
import java.time.temporal.TemporalAdjusters;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

	public List<Trip> getLastMonthTrips(Idul userIDul) {
		LocalDateTime firstDayOfMonth = LocalDateTime.now()
				.withHour(0)
				.withMinute(0)
				.withSecond(0)
				.withNano(0)
				.with(TemporalAdjusters.firstDayOfMonth());
		return tripRepository.getUserTrips(userIDul)
				.stream()
				.filter(o -> o.getStart().compareTo(firstDayOfMonth) > 0)
				.toList();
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

	public String getUserFavoriteStation(Idul userIDul) {
		List<Trip> trips = tripRepository.getUserTrips(userIDul);
		Map<String, Integer> stationsUsed = new HashMap<>();
		String favoriteStation = "";
		Integer maxStationUsage = 0;

		for (Trip trip : trips) {
			String from = trip.getFromStation().getName();
			String to = trip.getToStation().getName();

			Integer countFrom = stationsUsed.getOrDefault(from, 0);
			stationsUsed.put(from, countFrom + 1);
			Integer countTo = stationsUsed.getOrDefault(to, 0);
			stationsUsed.put(to, countTo + 1);
		}
		for (String key : stationsUsed.keySet()) {
			if (stationsUsed.get(key) > maxStationUsage) {
				maxStationUsage = stationsUsed.get(key);
				favoriteStation = key;
			}
		}
		return favoriteStation;
	}

	public void updateTrip(User user, Station toStation) {
		Trip trip = tripRepository.currentTripForUser(user);
		trip.endNowAtStation(toStation);
		tripRepository.update(trip);
	}
}
