package ca.ulaval.glo4003.auth.domain;

import ca.ulaval.glo4003.common.domain.util.DateUtil;

import java.time.LocalDateTime;
import java.time.Period;
import java.time.temporal.ChronoUnit;

public class Auth {
	private final String token;
	private final int minutes;

	private final String userId;
	private final LocalDateTime createdOn;

	public Auth(String token, int minutes, LocalDateTime createdOn, String userId) {
		this.token = token;
		this.minutes = minutes;
		this.createdOn = createdOn;
		this.userId = userId;
	}

	public String getToken() {
		return token;
	}

	public int getMinutes() {
		return minutes;
	}

	public String getUserId() {
		return userId;
	}

	public LocalDateTime getCreatedOn() {
		return createdOn;
	}

	public boolean isExpired() {
		return ChronoUnit.MINUTES.between(createdOn, DateUtil.getUtcNow().toLocalTime()) > minutes;
	}
}
