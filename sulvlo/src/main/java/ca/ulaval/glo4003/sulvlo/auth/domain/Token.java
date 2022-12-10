package ca.ulaval.glo4003.sulvlo.auth.domain;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class Token {
	private final String tokenNumber;
	private final int minutes;
	private final LocalDateTime createdOn;

	private Boolean revoked;

	public Token(String tokenNumber, int minutes, LocalDateTime createdOn) {
		this.tokenNumber = tokenNumber;
		this.minutes = minutes;
		this.createdOn = createdOn;
		this.revoked = false;
	}

	public void revoke() {
		this.revoked = true;
	}

	public boolean isExpired() {
		if (revoked) {
			return true;
		}
		return ChronoUnit.MINUTES.between(createdOn, LocalDateTime.now()) > minutes;
	}

	public String tokenNumber() {
		return tokenNumber;
	}

	public int minutes() {
		return minutes;
	}

	public LocalDateTime createdOn() {
		return createdOn;
	}

	public boolean isValid(String otherTokenNumber) {
		return !isExpired()
				&& tokenNumber.equals(otherTokenNumber);
	}
}