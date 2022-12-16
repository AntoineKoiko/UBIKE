package ca.ulaval.glo4003.sulvlo.trip.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class TripFactory {
	public Trip createTrip(String bikeSerialNumber, String fromStationName, Reason reason) {
		return new Trip(fromStationName, LocalDateTime.now(), bikeSerialNumber, reason, UUID.randomUUID().toString());
	}
}
