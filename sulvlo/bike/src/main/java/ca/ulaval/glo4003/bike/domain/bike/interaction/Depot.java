package ca.ulaval.glo4003.bike.domain.bike.interaction;

import ca.ulaval.glo4003.user.domain.User;

import java.time.LocalDateTime;

public class Depot extends UserBikeInteraction {

	public final Boolean withCharge;

	public Depot(LocalDateTime start, User user, Boolean withCharge) {
		super(start, user);
		this.withCharge = withCharge;
	}

	public Boolean isWithCharge() {
		return withCharge;
	}

	public long computeChargeTimeMinutes() {
		if (!withCharge) {
			return 0;
		}
		return computeInteractionTimeMinutes();
	}

	@Override
	public long computeDischargeTimeMinutes() {
		return 0;
	}
}
