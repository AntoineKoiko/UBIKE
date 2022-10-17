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
			computedCharge = computedCharge - computeDischarge(interaction) + computeCharge(interaction);
		}
		return computedCharge;
	}

	private double computeDischarge(UserBikeInteraction interaction) {
		return interaction.computeDischargeTimeMinutes() * 0.5;
	}

	private double computeCharge(UserBikeInteraction interaction) {
		return interaction.computeChargeTimeMinutes() * 0.2;
	}
}
