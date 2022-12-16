package ca.ulaval.glo4003.sulvlo.app.bike;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.sulvlo.bike.domain.BikeBatteryHub;
import ca.ulaval.glo4003.sulvlo.bike.domain.BikeRepository;
import ca.ulaval.glo4003.sulvlo.bike.external.BikeInteractionRepository;
import ca.ulaval.glo4003.sulvlo.bike.infra.BikeDtoDao;
import ca.ulaval.glo4003.sulvlo.bike.infra.BikeInfraDto;
import ca.ulaval.glo4003.sulvlo.bike.infra.memory.BikeInteractionMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.bike.infra.memory.BikeInteractionRepositoryImpl;
import ca.ulaval.glo4003.sulvlo.bike.infra.memory.BikeMemoryFactory;
import ca.ulaval.glo4003.sulvlo.bike.infra.memory.BikeRepositoryImpl;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDtoDao;

import java.util.ArrayList;
import java.util.List;

@InjectionFactory
public class BikeInfraInjectionFactory {
	@Component(uniqueName = "bikeInfraDtos")
	public List<BikeInfraDto> createBikeInfraDtos() {
		return new ArrayList<>();
	}

	@Component(uniqueName = "bikeRepository")
	public BikeRepository createBikeRepository(@Autowired(uniqueName = "bikeDtoDao") BikeDtoDao bikeDtoDao,
	                                           @Autowired(uniqueName = "bikeBatteryHub") BikeBatteryHub bikeBatteryHub) {
		return new BikeRepositoryImpl(bikeDtoDao, new BikeMemoryFactory(bikeBatteryHub));
	}

	@Component(uniqueName = "bikeInteractionRepository")
	public BikeInteractionRepository createBikeInteractionRepository(
			@Autowired(uniqueName = "tripDtoDao") TripDtoDao tripDtoDao) {
		return new BikeInteractionRepositoryImpl(tripDtoDao, new BikeInteractionMemoryAssembler());
	}
}
