package ca.ulaval.glo4003.bike.domain.station;

import ca.ulaval.glo4003.bike.domain.bike.Bike;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Set;

@ExtendWith(MockitoExtension.class)
class StationTest {
	private final String anyLocation = "locationName";
	private final String anyName = "name";
	private final Integer anyCapacity = 12;
	private final Boolean withCharge = true;
	private final int bikeLocationNumber = 1;
	@Mock
	private BikeLocation anyBikeLocation;
	private Station station;

	@BeforeEach
	void givenStation() {
		Mockito.when(anyBikeLocation.getNumber()).thenReturn(bikeLocationNumber);
		station = new Station(anyLocation, anyName, anyCapacity, Set.of(anyBikeLocation), withCharge);
	}

	@Test
	void givenBikeLocationWithBike_whenRemoveBike_thenBikeIsRemoved() {
		//given
		Mockito.when(anyBikeLocation.hasBike()).thenReturn(true);
		//when
		station.removeBike(bikeLocationNumber);
		//then
		Mockito.verify(anyBikeLocation, Mockito.times(1)).removeBike();
	}

	@Test
	void givenBikeLocationWithNoBike_whenRemoveBike_thenRunTimeException() {
		//given
		//when
		Executable bikeSupplier = () -> station.removeBike(bikeLocationNumber);
		//then
		Assertions.assertThrows(RuntimeException.class, bikeSupplier);
	}

	@Test
	void givenBikeLocationWithNoBikeAtLocation_whenRemoveBike_thenRunTimeException() {
		//given
		int invalidLocation = 1444;
		//when
		Executable bikeSupplier = () -> station.removeBike(invalidLocation);
		//then
		Assertions.assertThrows(RuntimeException.class, bikeSupplier);
	}

	@Test
	void givenStationWithLocation_whenAddBike_thenLocationHasBike() {
		//given
		//when
		station.addBike(bikeLocationNumber, Mockito.mock(Bike.class));
		Mockito.when(anyBikeLocation.hasBike()).thenReturn(true);
		//then
		Assertions.assertTrue(station.locationHasBike(bikeLocationNumber));
	}
}