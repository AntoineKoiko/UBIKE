package ca.ulaval.glo4003.sulvlo.trip;


import ca.ulaval.glo4003.bike.domain.trip.Trip;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;

import java.util.ArrayList;
import java.util.List;

@InjectionFactory
public class TripRepositoryInjectionFactory {
	@Component(uniqueName = "trips")
	public List<Trip> createTrips() {
		return new ArrayList<>();
	}
}
