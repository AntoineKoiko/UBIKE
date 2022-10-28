package ca.ulaval.glo4003.bike.domain.station;

import ca.ulaval.glo4003.bike.domain.bike.Bike;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class BikeLocationTest {
	private final int anyNumber = 3;
	@Mock
	private Bike anyBike;
	private BikeLocation bikeLocation;

	@BeforeEach
	void givenBikeLocation() {
		bikeLocation = new BikeLocation(anyNumber, anyBike);
	}

	@Test
	void givenBikeLocationWithBike_whenRemoveBike_ThenHasNoBike() {
		//given
		//when
		bikeLocation.removeBike();
		//then
		Assertions.assertFalse(bikeLocation.hasBike());
	}

	@Test
	void givenBikeLocationWithNoBike_whenRemoveBike_thenRunTimeException() {
		//given
		bikeLocation.removeBike();
		//when
		Executable addBike = () -> bikeLocation.removeBike();
		//then
		Assertions.assertThrows(RuntimeException.class, addBike);
	}

	@Test
	void givenBikeLocationWithNoBike_whenAddBike_thenHasBike() {
		//given
		bikeLocation.removeBike();
		//when
		bikeLocation.addBike(anyBike);
		//then
		Assertions.assertTrue(bikeLocation.hasBike());
	}

	@Test
	void givenBikeLocationWithBike_whenAddBike_thenRunTimeException() {
		//given
		//when
		Executable addBike = () -> bikeLocation.addBike(anyBike);
		//then
		Assertions.assertThrows(RuntimeException.class, addBike);
	}
}