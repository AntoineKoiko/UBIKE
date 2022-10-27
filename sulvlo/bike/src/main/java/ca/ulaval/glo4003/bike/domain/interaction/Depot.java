package ca.ulaval.glo4003.bike.domain.interaction;

import ca.ulaval.glo4003.user.domain.User;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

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
		return computeInteractionTime(ChronoUnit.MINUTES);
	}

	@Override
	public long computeDischargeTimeMinutes() {
		return 0;
	}
}
