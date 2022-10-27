package ca.ulaval.glo4003.bike.domain.bike.battery;

import ca.ulaval.glo4003.bike.domain.interaction.UserBikeInteraction;

import java.util.List;

public class BikeBattery {
	private final double initialChargePercent;

	public BikeBattery(double initialChargePercent) {
		if (initialChargePercent > 1 || initialChargePercent < 0) {
			throw new RuntimeException();
		}
		this.initialChargePercent = initialChargePercent;
	}

	public double computeCharge(List<UserBikeInteraction> userBikeInteractions) {
		double computedCharge = initialChargePercent;
		for (UserBikeInteraction interaction : userBikeInteractions) {
			computedCharge = computedCharge - computeMaximumDischarge(interaction, computedCharge);
			computedCharge = computedCharge + computeMaximumCharge(interaction, computedCharge);
		}
		return computedCharge;
	}

	private double computeMaximumDischarge(UserBikeInteraction interaction, double computedCharge) {
		double discharge = (interaction.computeDischargeTimeMinutes() * 0.5) / 100;
		if (computedCharge - discharge <= 0) {
			return computedCharge;
		} else {
			return discharge;
		}
	}

	private double computeMaximumCharge(UserBikeInteraction interaction, double computedCharge) {
		double charge = (interaction.computeChargeTimeMinutes() * 0.2) / 100;
		if (charge + computedCharge >= 1) {
			return 1 - computedCharge;
		} else {
			return charge;
		}
	}
}
