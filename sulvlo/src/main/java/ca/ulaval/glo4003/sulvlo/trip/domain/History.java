package ca.ulaval.glo4003.sulvlo.trip.domain;

import ca.ulaval.glo4003.sulvlo.pass.domain.PassUsageDto;

import java.util.List;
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
        List<Trip> relatedTrips = trips.stream().filter(trip -> trip.hasBikeSerialNumber(bikeSerialNumber)).toList();
        relatedTrips.forEach(trip -> trip.endNowAtStation(toStation));
        return new PassUsageDto(TimeUnit.MINUTES, Math.toIntExact(relatedTrips.stream().map(Trip::computeTimeMinutes).reduce(Long::sum).orElse(0L)));
    }

    public List<Trip> getTrips() {
        return trips;
    }
}
