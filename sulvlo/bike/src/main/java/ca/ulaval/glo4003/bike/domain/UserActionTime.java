package ca.ulaval.glo4003.bike.domain;

import ca.ulaval.glo4003.user.domain.User;

import java.time.LocalDateTime;

public class UserActionTime {

	protected LocalDateTime start;
	protected LocalDateTime end;
	private User user;

	public UserActionTime(LocalDateTime start, User user) {
		this.start = start;
		this.end = null;
		this.user = user;
	}

	public User getUser() {
		return user;
	}

	public LocalDateTime getEnd() {
		return end;
	}

	public void setEnd(LocalDateTime end) {
		if (this.end != null) {
			throw new RuntimeException("Cannot change end time, already set");
		}
		this.end = end;
	}

	public LocalDateTime getStart() {
		return start;
	}

}
