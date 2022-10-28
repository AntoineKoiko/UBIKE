package ca.ulaval.glo4003.bike.domain.bike;

import ca.ulaval.glo4003.bike.domain.bike.battery.BikeBattery;
import ca.ulaval.glo4003.bike.domain.interaction.Depot;
import ca.ulaval.glo4003.bike.domain.interaction.Lease;
import ca.ulaval.glo4003.bike.domain.interaction.UserBikeInteraction;
import ca.ulaval.glo4003.user.domain.Identification;
import ca.ulaval.glo4003.user.domain.LoginInfo;
import ca.ulaval.glo4003.user.domain.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class BikeTest {
	private List<UserBikeInteraction> userBikeInteractions;
	@Mock
	private BikeBattery bikeBattery;
	private Bike bike;
	private User anyUser;


	@BeforeEach
	void givenBike() {
		userBikeInteractions = new ArrayList<>();
		bike = new Bike(bikeBattery, userBikeInteractions);
		anyUser = new User(Mockito.mock(LoginInfo.class), Mockito.mock(Identification.class));
	}

	@Test
	void givenBikeNotInDepot_whenDepot_thenAddDepot() {
		//given
		Depot depot = Mockito.mock(Depot.class);
		//when
		bike.deposit(depot);
		//then
		Assertions.assertTrue(bike.isInDepot());
	}

	@Test
	void givenBikeInDepot_whenDepot_thenRunTimeException() {
		//given
		Depot depot = Mockito.mock(Depot.class);
		userBikeInteractions.add(depot);
		//when
		Executable depotBike = () -> bike.deposit(depot);
		//then
		Assertions.assertThrows(RuntimeException.class, depotBike);
	}

	@Test
	void givenBikeNotInLeaseAndBatteryMoreThan20percent_whenLease_thenAddLease() {
		//given
		Lease lease = Mockito.mock(Lease.class);
		double chargeMoreThan20Percent = 0.2;
		Mockito.when(bikeBattery.computeCharge(userBikeInteractions)).thenReturn(chargeMoreThan20Percent);
		//when
		bike.lease(lease);
		//then
		Assertions.assertTrue(bike.isInLeasing());
	}

	@Test
	void givenBikeInLeaseAndBatteryMoreThan20percent_whenLease_thenRunTimeException() {
		//given
		Lease lease = Mockito.mock(Lease.class);
		userBikeInteractions.add(lease);
		double chargeMoreThan20Percent = 0.2;
		Mockito.lenient().when(bikeBattery.computeCharge(userBikeInteractions)).thenReturn(chargeMoreThan20Percent);
		//when
		Executable leaseBike = () -> bike.lease(lease);
		//then
		Assertions.assertThrows(RuntimeException.class, leaseBike);
	}

	@Test
	void givenBikeNotInLeaseAndChargeLessThan20percent_whenLease_thenRunTimeException() {
		//given
		Lease lease = Mockito.mock(Lease.class);
		double chargeLessThan20Percent = 0.1;
		Mockito.when(bikeBattery.computeCharge(userBikeInteractions)).thenReturn(chargeLessThan20Percent);
		//when
		Executable leaseBike = () -> bike.lease(lease);
		//then
		Assertions.assertThrows(RuntimeException.class, leaseBike);
	}

	@Test
	void givenLeaseWithUser_whenIsInLeasingFor_thenTrue() {
		//given
		Lease lease = Mockito.mock(Lease.class);
		double chargeMoreThan20Percent = 0.2;
		Mockito.when(bikeBattery.computeCharge(userBikeInteractions)).thenReturn(chargeMoreThan20Percent);
		Mockito.when(lease.getUser()).thenReturn(anyUser);
		bike.lease(lease);
		//when
		boolean inLeasingForUser = bike.isInLeasingFor(anyUser);
		//then
		Assertions.assertTrue(inLeasingForUser);
	}
}