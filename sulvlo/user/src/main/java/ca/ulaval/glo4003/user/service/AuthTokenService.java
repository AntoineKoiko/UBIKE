package ca.ulaval.glo4003.user.service;

import ca.ulaval.glo4003.user.domain.User;

public interface AuthTokenService {
	String generateToken(User user);
}
