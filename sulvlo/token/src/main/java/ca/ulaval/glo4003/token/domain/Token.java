package ca.ulaval.glo4003.token.domain;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class Token {
	private final String tokenNumber;
	private final int minutes;
	private final LocalDateTime createdOn;

	public Token(String tokenNumber, int minutes, LocalDateTime createdOn) {
		this.tokenNumber = tokenNumber;
		this.minutes = minutes;
		this.createdOn = createdOn;
	}

	public boolean isExpired() {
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

}