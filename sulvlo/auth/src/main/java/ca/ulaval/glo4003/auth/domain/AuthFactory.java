package ca.ulaval.glo4003.auth.domain;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.User;

import java.time.LocalDateTime;
import java.util.UUID;

@Component(uniqueName = "authFactory")
public class AuthFactory {
	private static final int TOKEN_MAX_VALID_MINUTES = 60;

	public Auth createAuth(User user) {
		String newToken = UUID.randomUUID().toString();
		return new Auth(newToken, TOKEN_MAX_VALID_MINUTES, LocalDateTime.now(), user);
	}
}
