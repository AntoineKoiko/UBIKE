package ca.ulaval.glo4003.sulvlo.trip.domain;

import ca.ulaval.glo4003.sulvlo.pass.domain.PassUsageDto;

import java.security.InvalidParameterException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class History {
    private final List<Trip> trips;
    private final TripFactory tripFactory;

    public History(List<Trip> trips, TripFactory tripFactory) {
        this.trips = trips;
        this.tripFactory = tripFactory;
    }

    public void addTrip(String bikeSerialNumber, String fromStation, Reason reason) {
        Trip trip = tripFactory.createTrip(bikeSerialNumber, fromStation, reason);

        if (trips.stream().anyMatch(otherTrip -> otherTrip.isDuplicate(trip))) {
            throw new RuntimeException("Duplicate trip found");
        }

        trips.add(trip);
    }

    public PassUsageDto endTrip(String bikeSerialNumber, String toStation) {
        List<Trip> relatedTrips = trips.stream()
                .filter(trip -> trip.hasBikeSerialNumber(bikeSerialNumber)).toList();

        relatedTrips.forEach(trip -> trip.endNowAtStation(toStation));

        return new PassUsageDto(TimeUnit.MINUTES, Math.toIntExact(relatedTrips.stream().map(Trip::computeTimeMinutes).reduce(Long::sum).orElse(0L)));
    }

    public List<Trip> getTrips() {
        return trips;
    }

    public Trip findTripById(String tripId) {
        return trips.stream()
                .filter(trip -> trip.getTripNumber().equals(tripId)).findFirst()
                .orElseThrow(() -> new InvalidParameterException("Not a valid tripId for history"));
    }

    public List<String> getTripNumbers() {
        return trips.stream().map(Trip::getTripNumber).toList();
    }

    public String computeFavoriteStationName() {
        Map<String, Integer> stationsUsed = new HashMap<>();
        String favoriteStation = "";
        Integer maxStationUsage = 0;

        for (Trip trip : trips) {
            if (trip.hasEnded() && trip.isLease()) {
                String from = trip.getFromStationName();
                String to = trip.getToStationName().get();

                Integer countFrom = stationsUsed.getOrDefault(from, 0);
                stationsUsed.put(from, countFrom + 1);
                Integer countTo = stationsUsed.getOrDefault(to, 0);
                stationsUsed.put(to, countTo + 1);
            }
        }
        for (String potentialFavStation : stationsUsed.keySet()) {
            if (stationsUsed.get(potentialFavStation) > maxStationUsage) {
                maxStationUsage = stationsUsed.get(potentialFavStation);
                favoriteStation = potentialFavStation;
            }
        }
        return favoriteStation;
    }

    public long computeTotalTripTime() {
        return trips.stream().filter(Trip::hasEnded).filter(Trip::isLease)
                .mapToLong(Trip::computeTimeMinutes)
                .sum();
    }

    public double computeAverageTripTime() {
        return trips.stream().filter(Trip::hasEnded).filter(Trip::isLease)
                .mapToLong(Trip::computeTimeMinutes)
                .average().orElse(0d);
    }

    public long computeNumberOfTrips() {
        return trips.stream().filter(Trip::hasEnded).filter(Trip::isLease)
                .count();
    }
}
