package ca.ulaval.glo4003.bike.domain.battery;

import ca.ulaval.glo4003.bike.domain.interaction.UserBikeInteraction;

import java.util.List;

public class BikeBattery {
	private final double initialCharge;

	public BikeBattery(double initialCharge) {
		this.initialCharge = initialCharge;
	}

	public double computeCharge(List<UserBikeInteraction> userBikeInteractions) {
		double computedCharge = initialCharge;
		for (UserBikeInteraction interaction : userBikeInteractions) {
			computedCharge = computedCharge - computeMaximumDischarge(interaction, computedCharge) +
					computeMaximumCharge(interaction, computedCharge);
		}
		return computedCharge;
	}

	private double computeMaximumDischarge(UserBikeInteraction interaction, double computedCharge) {
		double discharge = interaction.computeDischargeTimeMinutes() * 0.5;
		if (computedCharge - discharge <= 0) {
			return computedCharge;
		} else {
			return discharge;
		}
	}

	private double computeMaximumCharge(UserBikeInteraction interaction, double computedCharge) {
		double charge = interaction.computeChargeTimeMinutes() * 0.2;
		if (charge + computedCharge >= 100) {
			return 100 - computedCharge;
		} else {
			return charge;
		}
	}
}
