package ca.ulaval.glo4003.sulvlo.station.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Role;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationModeException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class StationTest {

	private Station station;

	@Mock
	private BikeRack bikeRack;


	@BeforeEach
	void setUp() {
		station = new Station(bikeRack, "PEPS", "PEPS #1", StationMode.OK, "1");
	}

	@Test
	void givenOkStation_whenSetInRepairMode_thenStationModeIsInRepair() {
		//given
		//when
		station.setInRepairMode();
		//then
		Assertions.assertEquals(StationMode.REPAIR, station.getStationMode());
	}

	@Test
	void givenStationInRepairMode_whenRemoveBike_thenThrowStationModeException() {
		//given
		station.setInRepairMode();
		//when
		Executable newInstance = () -> station.removeBikeForLease(4);
		//then
		Assertions.assertThrows(StationModeException.class, newInstance);
	}

	@Test
	void givenStationInRepairMode_whenAddBike_thenThrowStationModeException() {
		//given
		station.setInRepairMode();
		//when
		Executable newInstance = () -> station.addBike(null, 4);
		//then
		Assertions.assertThrows(StationModeException.class, newInstance);
	}

	@Test
	void givenStationInRepairMode_whenSetInServiceAsTechnician_thenStationIsInService() throws StationModeException {
		//given
		station.setInRepairMode();
		//when
		station.setInService(Role.TECH);
		//then
		Assertions.assertEquals(StationMode.OK, station.getStationMode());
	}

	@Test
	void givenStationInRepairMode_whenSetInServiceAsClient_thenStationModeExceptionIsThrown() {
		//given
		station.setInRepairMode();
		//when
		Executable newInstance = () -> station.setInService(Role.CLIENT);
		//then
		Assertions.assertThrows(StationModeException.class, newInstance);
	}

}