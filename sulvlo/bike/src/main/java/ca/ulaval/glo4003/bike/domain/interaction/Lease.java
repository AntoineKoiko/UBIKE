package ca.ulaval.glo4003.bike.domain.interaction;

import ca.ulaval.glo4003.user.domain.User;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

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
		return computeInteractionTime(ChronoUnit.MINUTES);
	}
}
