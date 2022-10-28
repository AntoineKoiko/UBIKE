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
class LeaseTest {
	private final LocalDateTime anyStartTime = LocalDateTime.now().minus(1, ChronoUnit.MINUTES);
	private final User anyUser = new User(Mockito.mock(LoginInfo.class), Mockito.mock(Identification.class));
	private Lease lease;

	@Test
	void givenLease_whenComputeChargeTimeMinutes_then0() {
		//given
		lease = new Lease(anyStartTime, anyUser);
		//when
		long chargeTimeMinutes = lease.computeChargeTimeMinutes();
		//then
		Assertions.assertEquals(0, chargeTimeMinutes);
	}


	@Test
	void givenAnyDepot_whenComputeDischargeTimeMinutes_thenDischargeTime() {
		//given
		lease = new Lease(anyStartTime, anyUser);
		//when
		long dischargeTimeMinutes = lease.computeDischargeTimeMinutes();
		//then
		Assertions.assertEquals(1, dischargeTimeMinutes);
	}

}