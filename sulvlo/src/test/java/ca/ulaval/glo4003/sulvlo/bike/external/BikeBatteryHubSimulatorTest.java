/**
 * 
 */
package ca.ulaval.glo4003.sulvlo.bike.external;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import ca.ulaval.glo4003.sulvlo.bike.infra.memory.BikeInteractionMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.bike.infra.memory.BikeInteractionRepositoryImpl;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDtoDao;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripInfraDto;
import ca.ulaval.glo4003.sulvlo.trip.infra.memory.TripDtoDaoImpl;

@ExtendWith(MockitoExtension.class)
public class BikeBatteryHubSimulatorTest {

	private BikeBatteryHubSimulator bikeBatteryHubSimulator;

	private List<TripInfraDto> tripInfraDtos;
	private TripDtoDao tripDtoDao;

	private BikeInteractionRepository bikeInteractionRepository;
	private BikeInteractionMemoryAssembler bikeInteractionAssembler;

	@BeforeEach
	void setup() {
		tripInfraDtos = new ArrayList<>();
		bikeInteractionAssembler = new BikeInteractionMemoryAssembler();
		tripDtoDao = new TripDtoDaoImpl(tripInfraDtos);
		bikeInteractionRepository = new BikeInteractionRepositoryImpl(tripDtoDao, bikeInteractionAssembler);
		bikeBatteryHubSimulator = new BikeBatteryHubSimulator(bikeInteractionRepository);
	}

	@Test
	void givenBikeSerialNumber_whenComputingCharge_thenReturnComputedCharge() {
		// given
		String bikeSerialNumber = "1234";
		//when 
		
		double ComputedCharge = bikeBatteryHubSimulator.computeCharge(bikeSerialNumber);
		//then
		Assertions.assertNotNull(ComputedCharge);
	}
}
