package ca.ulaval.glo4003.sulvlo.station.domain;

import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.BikeLocationException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationRackException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashSet;
import java.util.Set;

import static org.mockito.Mockito.lenient;

@ExtendWith(MockitoExtension.class)
class BikeRackTest {

	@Mock
	private BikeLocation bikeLocation1;

	@Mock
	private BikeLocation bikeLocation2;

	private Set<BikeLocation> bikeLocationSet;
	private BikeRack bikeRack;

	@BeforeEach
	void setUpTestSuite() {
		bikeLocationSet = new HashSet<>();
		lenient().when(bikeLocation1.getNumber()).thenReturn(1);
		lenient().when(bikeLocation2.getNumber()).thenReturn(2);
		bikeLocationSet.add(bikeLocation1);
		bikeLocationSet.add(bikeLocation2);
		bikeRack = new BikeRack(bikeLocationSet);
	}

	@Test
	void givenNotExistingIndexInRack_whenRemoveBike_thenThrowStationRackException() {
		//given
		int index = 3;
		//when
		Executable newInstance = () -> bikeRack.removeBike(index);
		//then
		Assertions.assertThrows(StationRackException.class, newInstance);
	}

	@Test
	void givenNotExistingIndexInRack_whenAddBikeAtWrongIndex_thenThrowStationRackException() {
		//given
		Bike bike = null;
		int index = 3;
		//when
		Executable newInstance = () -> bikeRack.addBike(index, bike);
		//then
		Assertions.assertThrows(StationRackException.class, newInstance);
	}

	@Test
	void givenNotEmptyIndexInRack_whenAddBike_thenThrowStationRackException() {
		//given
		Bike bike = null;
		int index = 1;
		lenient().when(bikeLocation1.hasBike()).thenReturn(true);
		//when
		Executable newInstance = () -> bikeRack.addBike(index, bike);
		//then
		Assertions.assertThrows(StationRackException.class, newInstance);
	}

	@Test
	void givenEmptyLocationIndex_whenAddBike_thenBikeIsAdded() {
		//given
		Bike bike = null;
		int index = 1;
		lenient().when(bikeLocation1.hasBike()).thenReturn(false);
		//when
		Executable newInstance = () -> bikeRack.addBike(index, bike);
		//then
		Assertions.assertDoesNotThrow(newInstance);
	}

	@Test
	void givenEmptyLocationIndex_whenRemoveBike_thenThrowStationRackException() throws BikeLocationException {
		//given
		int index = 1;
		lenient().when(bikeLocation1.removeBike()).thenThrow(BikeLocationException.class);
		//when
		Executable newInstance = () -> bikeRack.removeBike(index);
		//then
		Assertions.assertThrows(BikeLocationException.class, newInstance);
	}
}