package ca.ulaval.glo4003.sulvlo.app.trip;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.trip.domain.History;
import ca.ulaval.glo4003.sulvlo.trip.domain.HistoryRepository;
import ca.ulaval.glo4003.sulvlo.trip.domain.Reason;
import ca.ulaval.glo4003.sulvlo.trip.domain.Trip;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripInfraDto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@InjectionFactory
public class TripDataInjectionFactory {
	@Component(uniqueName = "tripInfraDtos")
	public List<TripInfraDto> createTrips() {
		return new ArrayList<>();
	}

	@Component(uniqueName = "jews")
	public List<TripInfraDto> createTrip(
			@Autowired(uniqueName = "historyRepository") HistoryRepository historyRepository) {
		History history = historyRepository.findByIdul(new Idul("SEBEY"));
		history.getTrips().add(new Trip("Entrée PEPS #3", LocalDateTime.now().minusMinutes(4),
				UUID.randomUUID().toString(), Optional.of("Entrée PEPS #3"),
				Optional.of(LocalDateTime.now()), Reason.LEASE, UUID.randomUUID().toString()));
		historyRepository.update(history, new Idul("SEBEY"));
		return new ArrayList<>();
	}
}
