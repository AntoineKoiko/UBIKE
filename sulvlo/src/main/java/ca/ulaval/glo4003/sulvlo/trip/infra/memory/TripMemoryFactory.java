package ca.ulaval.glo4003.sulvlo.trip.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.trip.domain.Trip;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripInfraDto;

@Component(uniqueName = "tripMemoryFactory")
public class TripMemoryFactory {
    public Trip createTrip(TripInfraDto tripInfraDto) {
        return new Trip(tripInfraDto.fromStationName(), tripInfraDto.start(), tripInfraDto.bikeSerialNumber(), tripInfraDto.toStationName(),
                tripInfraDto.end(), tripInfraDto.reason(), tripInfraDto.tripNumber());
    }
}
