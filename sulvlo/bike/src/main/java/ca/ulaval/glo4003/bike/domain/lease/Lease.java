package ca.ulaval.glo4003.bike.domain.lease;

import ca.ulaval.glo4003.bike.domain.UserActionTime;
import ca.ulaval.glo4003.user.domain.User;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class Lease extends UserActionTime {

	public Lease(LocalDateTime start, User user) {
		super(start, user);
	}

	public long computeLeaseTime() {
		if (this.end == null) {
			throw new RuntimeException("Cannot compute lease time, missing end time attribute");
		}
		return ChronoUnit.MINUTES.between(start, end);
	}
}
