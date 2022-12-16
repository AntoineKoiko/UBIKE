package ca.ulaval.glo4003.sulvlo.user.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.bike.domain.exception.BikeBatteryException;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.BikeActivationGenerator;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.MaintenanceGenerator;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWallet;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.BikeLocationException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationRackException;
import ca.ulaval.glo4003.sulvlo.trip.domain.History;
import ca.ulaval.glo4003.sulvlo.trip.domain.Reason;
import ca.ulaval.glo4003.sulvlo.trip.domain.TripException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.getAccountId;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TechUserTest {
	@Mock
	private History history;
	private AccountId accountId;
	@Mock
	private LeaseTokenFactory leaseTokenFactory;
	@Mock
	private PassWallet passWallet;
	@Mock
	private BikeActivationGenerator bikeActivationGenerator;
	@Mock
	private MaintenanceGenerator maintenanceGenerator;
	private List<Bike> bikes;
	private Optional<Token> leaseToken;
	private TechUser techUser;

	@BeforeEach
	void setUp() {
		accountId = getAccountId();
		bikes = new ArrayList<>();
		leaseToken = Optional.empty();
		techUser = new TechUser(accountId, bikes, history, leaseTokenFactory, leaseToken, passWallet,
				bikeActivationGenerator, maintenanceGenerator);
	}

	@Test
	void givenStationName_whenNotifyForMaintenance_thenGenerateMaintenanceDocument() {
		//given
		String stationName = UUID.randomUUID().toString();
		//when
		techUser.notifyMaintenance(stationName);
		//then
		verify(maintenanceGenerator).generateMaintenanceDocument(accountId, stationName);
	}

	@Test
	void givenBikeMaintenanceDepot_whenMaintenanceBike_thenRemoveBikeForMaintenance()
			throws BikeLocationException, StationRackException, BikeBatteryException, TripException {
		//given
		String stationName = UUID.randomUUID().toString();
		BikeMaintenanceDepot bikeMaintenanceDepot = mock(BikeMaintenanceDepot.class);
		List<Integer> bikeLocations = List.of(1, 2);
		//when
		techUser.maintenanceBike(bikeMaintenanceDepot, stationName, bikeLocations);
		//then
		verify(bikeMaintenanceDepot).removeBikeForMaintenance(bikeLocations);
	}

	@Test
	void givenBikeMaintenanceDepotWithBikes_whenMaintenanceBike_thenBikesAreAddedToUser()
			throws BikeLocationException, StationRackException, BikeBatteryException, TripException {
		//given
		String stationName = UUID.randomUUID().toString();
		BikeMaintenanceDepot bikeMaintenanceDepot = mock(BikeMaintenanceDepot.class);
		List<Bike> newBikes = List.of(mock(Bike.class));
		when(bikeMaintenanceDepot.removeBikeForMaintenance(anyList())).thenReturn(newBikes);
		//when
		techUser.maintenanceBike(bikeMaintenanceDepot, stationName, new ArrayList<>());
		//then
		Assertions.assertTrue(bikes.containsAll(newBikes));
	}

	@Test
	void givenBikeMaintenanceDepotWithBikes_whenMaintenanceBike_thenTripIsStartedForEachBike()
			throws BikeLocationException, StationRackException, BikeBatteryException, TripException {
		//given
		String stationName = UUID.randomUUID().toString();
		BikeMaintenanceDepot bikeMaintenanceDepot = mock(BikeMaintenanceDepot.class);
		List<Bike> newBikes = List.of(mock(Bike.class));
		when(bikeMaintenanceDepot.removeBikeForMaintenance(anyList())).thenReturn(newBikes);
		//when
		techUser.maintenanceBike(bikeMaintenanceDepot, stationName, new ArrayList<>());
		//then
		verify(history).addTrip(any(), eq(stationName), eq(Reason.MAINTENANCE));
	}
}