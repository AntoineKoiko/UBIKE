package ca.ulaval.glo4003.bike.domain.interaction;

import ca.ulaval.glo4003.user.domain.User;

import java.time.LocalDateTime;

public class Reparation extends UserBikeInteraction {

	public Reparation(LocalDateTime start, User user) {
		super(start, user);
	}

	@Override
	public long computeChargeTimeMinutes() {
		return 0;
	}

	@Override
	public long computeDischargeTimeMinutes() {
		return 0;
	}

}
