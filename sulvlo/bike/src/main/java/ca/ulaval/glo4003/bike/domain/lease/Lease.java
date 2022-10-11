package ca.ulaval.glo4003.bike.domain.lease;

import ca.ulaval.glo4003.user.domain.User;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class Lease {
	private LocalDateTime start;
	private LocalDateTime end;
	private User user;

	public Lease(LocalDateTime start, User user) {
		this.start = start;
		this.end = null;
		this.user = user;
	}

	public void setEnd(LocalDateTime end) {
		if (this.end != null) {
			throw new RuntimeException("Cannot change end time, already set");
		}
		this.end = end;
	}

	public long computeLeaseTime() {
		if (this.end == null) {
			throw new RuntimeException("Cannot compute lease time, missing end time attribute");
		}
		return ChronoUnit.MINUTES.between(start, end);
	}
}
