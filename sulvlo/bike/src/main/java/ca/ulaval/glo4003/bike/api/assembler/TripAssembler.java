package ca.ulaval.glo4003.bike.api.assembler;

import ca.ulaval.glo4003.bike.api.response.TripResponse;
import ca.ulaval.glo4003.bike.domain.trip.Trip;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

import java.util.List;

@Component(uniqueName = "tripAssembler")
public class TripAssembler {

	public List<TripResponse> toResponse(List<Trip> tripList) {
		return tripList.stream().map(TripAssembler::tripToResponse).toList();
	}

	private static TripResponse tripToResponse(Trip trip) {
		TripResponse tripResponse = new TripResponse();

		tripResponse.setFromStation(trip.getFromStation().getName());
		tripResponse.setToStation(trip.getToStation().getName());
		tripResponse.setStart(trip.getStart().toString());
		tripResponse.setEnd(trip.getEnd().toString());
		return tripResponse;
	}
}
