package ca.ulaval.glo4003.bike.domain.bike.interaction;

import ca.ulaval.glo4003.user.domain.User;

import java.time.LocalDateTime;

public class Lease extends UserBikeInteraction {

	public Lease(LocalDateTime start, User user) {
		super(start, user);
	}

	@Override
	public long computeChargeTimeMinutes() {
		return 0;
	}

	@Override
	public long computeDischargeTimeMinutes() {
		return computeInteractionTimeMinutes();
	}
}
