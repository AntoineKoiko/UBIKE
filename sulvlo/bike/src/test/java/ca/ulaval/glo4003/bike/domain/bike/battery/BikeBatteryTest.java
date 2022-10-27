package ca.ulaval.glo4003.bike.domain.bike.battery;

import ca.ulaval.glo4003.bike.domain.interaction.UserBikeInteraction;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class BikeBatteryTest {

	private final double anyInitialCharge = 0.5;
	private BikeBattery bikeBattery;

	@BeforeEach
	void setUp() {
		bikeBattery = new BikeBattery(anyInitialCharge);
	}

	@Test
	void givenNoInteraction_whencomputeCharge_thenInitialCharge() {
		//given
		List<UserBikeInteraction> interactions = new ArrayList<>();
		//when
		double charge = bikeBattery.computeCharge(interactions);
		//then
		Assertions.assertEquals(anyInitialCharge, charge);
	}

	@Test
	void givenInteractionWithCharge_whenComputeCharge_thenInitialChargePlusChargeTime() {
		//given
		long chargeTimeMinutes = 10;
		List<UserBikeInteraction> interactions = List.of(mockInteraction(chargeTimeMinutes, 0L));
		//when
		double charge = bikeBattery.computeCharge(interactions);
		//then
		Assertions.assertEquals(anyInitialCharge + 0.02, charge);
	}

	private static UserBikeInteraction mockInteraction(long chargeTimeMinutes, long discharge) {
		UserBikeInteraction userBikeInteraction = Mockito.mock(UserBikeInteraction.class);
		Mockito.when(userBikeInteraction.computeChargeTimeMinutes()).thenReturn(chargeTimeMinutes);
		Mockito.when(userBikeInteraction.computeDischargeTimeMinutes()).thenReturn(discharge);
		return userBikeInteraction;
	}

	@Test
	void givenInteractionWithDischarge_whenComputeCharge_thenInitialChargeMinusChargeTime() {
		//given
		long dischargeTimeMinutes = 10;
		List<UserBikeInteraction> interactions = List.of(mockInteraction(0L, dischargeTimeMinutes));
		//when
		double charge = bikeBattery.computeCharge(interactions);
		//then
		Assertions.assertEquals(anyInitialCharge - 0.05, charge);
	}
}