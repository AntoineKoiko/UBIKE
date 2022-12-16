package ca.ulaval.glo4003.sulvlo.station.domain;

import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.BikeLocationException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BikeLocationTest {

	@Mock
	private Bike bike;

	private String bikeSerialNumber;

	@BeforeEach
	void setUp() {
		bikeSerialNumber = UUID.randomUUID().toString();
	}

	@Test
	void givenBikeLocationWithBike_whenRemoveBike_thenBikeLocationHasNoBike() throws BikeLocationException {
		//given
		BikeLocation bikeLocation = new BikeLocation(1, Optional.of(bike));
		//when
		bikeLocation.removeBike();
		//then
		Assertions.assertFalse(bikeLocation.hasBike());
	}

	@Test
	void givenEmptyBikeLocation_whenRemoveBike_thenThrowBikeLocationException() {
		//given
		BikeLocation bikeLocation = new BikeLocation(1);
		//when
		Executable newInstance = bikeLocation::removeBike;
		//then
		Assertions.assertThrows(BikeLocationException.class, newInstance);
	}

	@Test
	void givenBikeLocationWithBike_whenRemove_thenBikeIsReturn() throws BikeLocationException {
		//given
		BikeLocation bikeLocation = new BikeLocation(1, Optional.of(bike));
		when(bike.getBikeSerialNumber()).thenReturn(bikeSerialNumber);
		//when
		Bike bike = bikeLocation.removeBike();
		//then
		Assertions.assertEquals(bike.getBikeSerialNumber(), bikeSerialNumber);
	}

	@Test
	void givenEmptyBikeLocation_whenAskHasBike_thenHasNotBike() {
		//given
		BikeLocation bikeLocation = new BikeLocation(1);
		//when
		boolean hasBike = bikeLocation.hasBike();
		//then
		Assertions.assertFalse(hasBike);
	}

	@Test
	void givenBikeLocationWithBike_whenAskHasBike_thenHasBike() {
		//given
		BikeLocation bikeLocation = new BikeLocation(1, Optional.of(bike));
		//when
		boolean hasBike = bikeLocation.hasBike();
		//then
		Assertions.assertTrue(hasBike);
	}

	@Test
	void givenBikeLocationWithNoBike_whenAddBike_thenBikeLocationHasBike() throws BikeLocationException {
		//given
		BikeLocation bikeLocation = new BikeLocation(1);
		//when
		bikeLocation.addBike(bike);
		//then
		Assertions.assertTrue(bikeLocation.hasBike());
	}

	@Test
	void givenBikeLocationWithNoBike_whenAddBike_thenSameBikeIsAdded() throws BikeLocationException {
		//given
		BikeLocation bikeLocation = new BikeLocation(1);
		when(bike.getBikeSerialNumber()).thenReturn(bikeSerialNumber);
		//when
		bikeLocation.addBike(bike);
		//then
		Assertions.assertEquals(bikeLocation.getBikeSerialNumber(), Optional.of(bikeSerialNumber));
	}

}
