package ca.ulaval.glo4003.bike.domain.station;

import ca.ulaval.glo4003.bike.domain.bike.Bike;
import ca.ulaval.glo4003.bike.domain.bike.BikeFactory;
import ca.ulaval.glo4003.bike.service.dto.StationDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.stream.IntStream;

@ExtendWith(MockitoExtension.class)
class StationFactoryTest {
	private final String anyName = "name";
	private final String anyLocation = "location";
	private final int anyCapacity = 10;
	@Mock
	private BikeFactory bikeFactory;
	@InjectMocks
	private StationFactory stationFactory;

	@BeforeEach
	void givenBikeFactory() {
		Mockito.when(bikeFactory.createBike()).thenReturn(Mockito.mock(Bike.class));
	}

	@Test
	void givenStationDto_whenCreateBikePopulatedStation_thenStationIsPopulatedAt80Percent() {
		//given
		StationDto stationDto = new StationDto(anyLocation, anyName, anyCapacity);
		//when
		Station bikePopulatedStation = stationFactory.createBikePopulatedStation(stationDto);
		//then
		Assertions.assertTrue(IntStream.range(1, 9).allMatch(bikePopulatedStation::locationHasBike));
	}
}