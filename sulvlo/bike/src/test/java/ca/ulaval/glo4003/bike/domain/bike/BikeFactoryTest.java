package ca.ulaval.glo4003.bike.domain.bike;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class BikeFactoryTest {
	@InjectMocks
	private BikeFactory bikeFactory;

	@Test
	void whenCreateBike_thenBikeWithInitialCharge() {
		//given
		//when
		Bike bike = bikeFactory.createBike();
		//then
		Assertions.assertEquals(0.8, bike.computeBatteryCharge());
	}
}