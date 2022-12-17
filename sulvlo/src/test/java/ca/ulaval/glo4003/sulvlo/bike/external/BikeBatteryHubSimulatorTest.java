/**
 *
 */
package ca.ulaval.glo4003.sulvlo.bike.external;

import ca.ulaval.glo4003.sulvlo.bike.infra.memory.BikeInteractionMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.bike.infra.memory.BikeInteractionRepositoryImpl;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDtoDao;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripInfraDto;
import ca.ulaval.glo4003.sulvlo.trip.infra.memory.TripDtoDaoImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class BikeBatteryHubSimulatorTest {

	private BikeBatteryHubSimulator bikeBatteryHubSimulator;

	@BeforeEach
	void setup() {
		List<TripInfraDto> tripInfraDtos = new ArrayList<>();
		BikeInteractionMemoryAssembler bikeInteractionAssembler = new BikeInteractionMemoryAssembler();
		TripDtoDao tripDtoDao = new TripDtoDaoImpl(tripInfraDtos);
		BikeInteractionRepository bikeInteractionRepository =
				new BikeInteractionRepositoryImpl(tripDtoDao, bikeInteractionAssembler);
		bikeBatteryHubSimulator = new BikeBatteryHubSimulator(bikeInteractionRepository);
	}

	@Test
	void givenBikeSerialNumberWithNoUserInteraction_whenComputingCharge_thenInitialComputedCharge() {
		// given
		String bikeSerialNumber = "1234";
		// when

		double ComputedCharge = bikeBatteryHubSimulator.computeCharge(bikeSerialNumber);
		// then
		Assertions.assertEquals(0.8, ComputedCharge);
	}
}
