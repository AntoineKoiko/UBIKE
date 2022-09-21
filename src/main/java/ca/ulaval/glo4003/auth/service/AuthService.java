package ca.ulaval.glo4003.auth.service;

import ca.ulaval.glo4003.auth.domain.Auth;
import ca.ulaval.glo4003.auth.domain.AuthRepository;
import ca.ulaval.glo4003.common.domain.util.DateUtil;

import java.util.Optional;
import java.util.UUID;

public class AuthService {
	private static final int TOKEN_MAX_VALID_MINUTES = 60;
	private final AuthRepository authRepository;

	public AuthService(AuthRepository authRepository) {
		this.authRepository = authRepository;
	}

	public boolean validateToken(String token, String userId) {
		return Optional.ofNullable(authRepository.findAuthWithUserId(token, userId)).map(Auth::isExpired).orElse(false);
	}

	public String generateToken(String userId) {
		String newToken = UUID.randomUUID().toString();
		authRepository.save(new Auth(newToken, TOKEN_MAX_VALID_MINUTES, DateUtil.getUtcNow(), userId));
		return newToken;
	}
}
