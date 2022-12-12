package ca.ulaval.glo4003.sulvlo.trip.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.trip.domain.Trip;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDto;

@Component(uniqueName = "tripMemoryFactory")
public class TripMemoryFactory {
    public Trip createTrip(TripDto tripDto) {
        return new Trip(tripDto.fromStationName(), tripDto.start(), tripDto.bikeSerialNumber(), tripDto.toStationName(),
                tripDto.end(), tripDto.reason());
    }
}
