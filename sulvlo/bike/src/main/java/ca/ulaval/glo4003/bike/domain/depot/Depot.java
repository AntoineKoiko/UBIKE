package ca.ulaval.glo4003.bike.domain.depot;

import ca.ulaval.glo4003.bike.domain.UserActionTime;
import ca.ulaval.glo4003.user.domain.User;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class Depot extends UserActionTime {

	public final Boolean withCharge;

	public Depot(LocalDateTime start, User user, Boolean withCharge) {
		super(start, user);
		this.withCharge = withCharge;
	}

	public Boolean getWithCharge() {
		return withCharge;
	}

	public long computeChargeTime() {
		if (this.end == null) {
			throw new RuntimeException("Cannot compute charge time, missing end time attribute");
		}
		if (!withCharge) {
			return 0;
		}
		return ChronoUnit.MINUTES.between(start, end);
	}
}
