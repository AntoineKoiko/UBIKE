package ca.ulaval.glo4003.sulvlo.app.trip;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.sulvlo.trip.domain.HistoryRepository;
import ca.ulaval.glo4003.sulvlo.trip.domain.TripFactory;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDtoDao;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripInfraDto;
import ca.ulaval.glo4003.sulvlo.trip.infra.memory.HistoryMemoryFactory;
import ca.ulaval.glo4003.sulvlo.trip.infra.memory.HistoryRepositoryImpl;
import ca.ulaval.glo4003.sulvlo.trip.infra.memory.TripDtoMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.trip.infra.memory.TripMemoryFactory;

import java.util.ArrayList;
import java.util.List;

@InjectionFactory
public class TripInfraInjectionFactory {
	@Component(uniqueName = "tripInfraDtos")
	public List<TripInfraDto> createTrips() {
		return new ArrayList<>();
	}

	@Component(uniqueName = "historyRepository")
	public HistoryRepository createHistoryRepositoryImpl(@Autowired(uniqueName = "tripDtoDao") TripDtoDao tripDtoDao) {
		return new HistoryRepositoryImpl(tripDtoDao,
				new HistoryMemoryFactory(new TripMemoryFactory(), new TripFactory()), new TripDtoMemoryAssembler());
	}
}
