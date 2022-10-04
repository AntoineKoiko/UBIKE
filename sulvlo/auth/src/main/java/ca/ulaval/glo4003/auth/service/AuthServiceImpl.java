package ca.ulaval.glo4003.auth.service;

import ca.ulaval.glo4003.auth.domain.Auth;
import ca.ulaval.glo4003.auth.domain.AuthFactory;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.token.domain.TokenRepository;
import ca.ulaval.glo4003.token.service.TokenValidationService;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.AuthTokenService;

import java.util.Optional;

@Component(uniqueName = "authService")
public class AuthServiceImpl implements AuthTokenService, TokenValidationService {

	private final TokenRepository<Auth> authRepository;
	private final AuthFactory authFactory;

	public AuthServiceImpl(@Autowired(uniqueName = "authRepository") TokenRepository<Auth> authRepository,
	                       @Autowired(uniqueName = "authFactory") AuthFactory authFactory) {
		this.authRepository = authRepository;
		this.authFactory = authFactory;
	}

	public boolean validateToken(String token, String userId) {
		return !Optional.ofNullable(authRepository.findByTokenNumberWithHolderNumber(token, userId))
				.map(Auth::isExpired).orElse(true);
	}

	public String generateToken(User user) {
		Auth auth = authFactory.createAuth(user);
		authRepository.save(
				auth);
		return auth.tokenNumber();
	}
}
