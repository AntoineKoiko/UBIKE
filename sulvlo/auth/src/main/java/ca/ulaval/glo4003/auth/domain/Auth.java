package ca.ulaval.glo4003.auth.domain;

import ca.ulaval.glo4003.token.domain.Token;
import ca.ulaval.glo4003.user.domain.User;

import java.time.LocalDateTime;

public class Auth extends Token {
	private final User user;

	public Auth(String token, int minutes, LocalDateTime createdOn, User user) {
		super(token, minutes, createdOn);
		this.user = user;
	}

	public User getUser() {
		return user;
	}
}
