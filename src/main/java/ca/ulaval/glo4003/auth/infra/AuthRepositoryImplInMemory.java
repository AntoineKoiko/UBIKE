package ca.ulaval.glo4003.auth.infra;

import ca.ulaval.glo4003.auth.domain.Auth;
import ca.ulaval.glo4003.auth.domain.AuthRepository;
import ca.ulaval.glo4003.injection.domain.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
public class AuthRepositoryImplInMemory implements AuthRepository {
	private final Map<String, Auth> auths = new HashMap<>();
	
	@Override
	public void save(Auth auth) {
		auths.putIfAbsent(auth.token(), auth);
	}

	@Override
	public Auth findAuthWithUserId(String token, String userId) {
		return Optional.ofNullable(auths.get(token)).filter(auth -> auth.userId().equals(userId)).orElse(null);
	}
}
