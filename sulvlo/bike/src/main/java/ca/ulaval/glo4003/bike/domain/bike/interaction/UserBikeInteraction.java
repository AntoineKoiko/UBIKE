package ca.ulaval.glo4003.bike.domain.bike.interaction;

import ca.ulaval.glo4003.user.domain.User;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public abstract class UserBikeInteraction {

	private final User user;
	protected LocalDateTime start;
	protected LocalDateTime end;

	protected UserBikeInteraction(LocalDateTime start, User user) {
		this.start = start;
		this.end = null;
		this.user = user;
	}

	public abstract long computeChargeTimeMinutes();

	public abstract long computeDischargeTimeMinutes();

	public User getUser() {
		return user;
	}

	public void endNow() {
		if (this.end != null) {
			throw new RuntimeException("Cannot change end time, already set");
		}
		this.end = LocalDateTime.now();
	}

	public LocalDateTime getStart() {
		return start;
	}

	public long computeInteractionTimeMinutes() {
		if (hasEnd()) {
			return ChronoUnit.MINUTES.between(start, end);
		} else {
			return ChronoUnit.MINUTES.between(start, LocalDateTime.now());
		}

	}

	public Boolean hasEnd() {
		return end != null;
	}

}
