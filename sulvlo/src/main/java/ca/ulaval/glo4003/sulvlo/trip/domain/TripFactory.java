package ca.ulaval.glo4003.sulvlo.trip.domain;

import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;

import java.time.LocalDateTime;

public class TripFactory {
    public Trip createTrip(String bikeSerialNumber, String fromStationName, Reason reason){
        return new Trip(fromStationName, LocalDateTime.now(), bikeSerialNumber, reason);
    }
}
