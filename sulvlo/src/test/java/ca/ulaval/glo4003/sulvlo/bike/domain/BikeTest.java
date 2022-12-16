package ca.ulaval.glo4003.sulvlo.bike.domain;

import ca.ulaval.glo4003.sulvlo.bike.domain.exception.BikeBatteryException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BikeTest {

	private Bike bike;

	@Mock
	private BikeBatteryHub bikeBatteryHub;
	private String bikeSerialNumber;

	@BeforeEach
	void setUp() {
		bikeSerialNumber = UUID.randomUUID().toString();
		bike = new Bike(bikeSerialNumber, bikeBatteryHub);
	}

	@Test
	void givenBikeBatteryBelow20Percent_whenValidateLease_thenBikeBatteryExceptionThrow() {
		//Given
		when(bikeBatteryHub.computeCharge(bikeSerialNumber)).thenReturn(0.1);
		//When
		Executable newInstance = () -> bike.validateLease();
		//Then
		Assertions.assertThrows(BikeBatteryException.class, newInstance);
	}

	@Test
	void givenBikeBatteryAbove20Percent_whenValidateLease_thenNoExceptionThrow() {
		//Given
		when(bikeBatteryHub.computeCharge(bikeSerialNumber)).thenReturn(0.8);
		//When
		Executable newInstance = () -> bike.validateLease();
		//Then
		Assertions.assertDoesNotThrow(newInstance);
	}

	@Test
	void givenBike_whenCompareBikeSerialNumber_thenBikeAreTheSame() {
		//Given
		Bike bike = new Bike(bikeSerialNumber, bikeBatteryHub);
		//When
		boolean result = bike.isBikeSerialNumber(bikeSerialNumber);
		//Then
		Assertions.assertTrue(result);
	}

	@Test
	void givenBike_whenCompareWrongSerialNumber_thenBikesAreNotTheSame() {
		//Given
		String wrongSerialNumber = UUID.randomUUID().toString();
		//When
		boolean result = bike.isBikeSerialNumber(wrongSerialNumber);
		//Then
		Assertions.assertFalse(result);
	}
}