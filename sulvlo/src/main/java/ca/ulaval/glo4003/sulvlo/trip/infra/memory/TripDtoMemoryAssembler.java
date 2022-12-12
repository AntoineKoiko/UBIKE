package ca.ulaval.glo4003.sulvlo.trip.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.trip.domain.Trip;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDto;

import java.util.List;
import java.util.stream.Collectors;

@Component(uniqueName = "tripDtoMemoryAssembler")
public class TripDtoMemoryAssembler {
    public List<TripDto> toDto(List<Trip> trips, Idul idul) {
        return trips.stream().map(trip -> new TripDto(idul, trip.getFromStationName(), trip.getStart(), trip.getToStationName(),
                trip.getEnd(), trip.getBikeSerialNumber(), trip.getReason())).collect(Collectors.toList());
    }
}
