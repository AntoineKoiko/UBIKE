package ca.ulaval.glo4003.bike.domain.bike.activation;

import ca.ulaval.glo4003.token.domain.Token;
import ca.ulaval.glo4003.user.domain.User;

import java.time.LocalDateTime;

public class Activation extends Token {
	private final User user;

	public Activation(String tokenNumber, int minutes, LocalDateTime createdOn, User user) {
		super(tokenNumber, minutes, createdOn);
		this.user = user;
	}

	public User getUser() {
		return user;
	}
}
