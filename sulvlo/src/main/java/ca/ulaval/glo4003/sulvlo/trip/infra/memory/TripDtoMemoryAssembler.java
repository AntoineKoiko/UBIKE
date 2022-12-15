package ca.ulaval.glo4003.sulvlo.trip.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.trip.domain.Trip;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripInfraDto;

import java.util.List;
import java.util.stream.Collectors;

@Component(uniqueName = "tripDtoMemoryAssembler")
public class TripDtoMemoryAssembler {
	public List<TripInfraDto> toDto(List<Trip> trips, AccountId accountId) {
		return trips.stream()
				.map(trip -> new TripInfraDto(accountId.getUniqueId(), trip.getFromStationName(), trip.getStart(),
						trip.getToStationName(),
						trip.getEnd(), trip.getBikeSerialNumber(), trip.getReason(), trip.getTripNumber()))
				.collect(Collectors.toList());
	}
}
