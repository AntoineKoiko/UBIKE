package ca.ulaval.glo4003.sulvlo.trip.domain;

import java.util.List;

public class History {
    private final List<Trip> trips;
    private final TripFactory tripFactory;

    public History(List<Trip> trips, TripFactory tripFactory) {
        this.trips = trips;
        this.tripFactory = tripFactory;
    }

    public void addTrip(String bikeSerialNumber, String fromStation, Reason reason){
        Trip trip = tripFactory.createTrip(bikeSerialNumber, fromStation, reason);
        if (trips.stream().anyMatch(otherTrip -> otherTrip.isDuplicate(trip))){
            throw new RuntimeException("Duplicate trip found");
        }
        trips.add(trip);
    }

    public void endTrip(String bikeSerialNumber, String toStation) {
        trips.stream().filter(trip -> trip.hasBikeSerialNumber(bikeSerialNumber)).forEach(trip -> trip.endNowAtStation(toStation));
    }
}
