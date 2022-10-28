package ca.ulaval.glo4003.bike.domain.interaction;

import ca.ulaval.glo4003.user.domain.Identification;
import ca.ulaval.glo4003.user.domain.LoginInfo;
import ca.ulaval.glo4003.user.domain.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@ExtendWith(MockitoExtension.class)
class DepotTest {
	private final LocalDateTime anyStartTime = LocalDateTime.now().minus(1, ChronoUnit.MINUTES);
	private final User anyUser = new User(Mockito.mock(LoginInfo.class), Mockito.mock(Identification.class));
	private Depot depot;

	@Test
	void givenDepotWithCharge_whenComputeChargeTimeMinutes_thenChargeTimeMinutes() {
		//given
		boolean isWithCharge = true;
		depot = new Depot(anyStartTime, anyUser, isWithCharge);
		//when
		long chargeTimeMinutes = depot.computeChargeTimeMinutes();
		//then
		Assertions.assertEquals(1, chargeTimeMinutes);
	}

	@Test
	void givenDepotWithNoCharge_whenComputeChargeTimeMinutes_thenNoCharge() {
		//given
		boolean isNotWithCharge = false;
		depot = new Depot(anyStartTime, anyUser, isNotWithCharge);
		//when
		long chargeTimeMinutes = depot.computeDischargeTimeMinutes();
		//then
		Assertions.assertEquals(0, chargeTimeMinutes);
	}

	@Test
	void givenAnyDepot_whenComputeDischargeTimeMinutes_then0() {
		//given
		depot = new Depot(anyStartTime, anyUser, false);
		//when
		long dischargeTimeMinutes = depot.computeDischargeTimeMinutes();
		//then
		Assertions.assertEquals(0, dischargeTimeMinutes);
	}
}