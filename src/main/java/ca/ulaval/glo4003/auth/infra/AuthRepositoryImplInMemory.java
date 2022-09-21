package ca.ulaval.glo4003.auth.infra;

import ca.ulaval.glo4003.auth.domain.Auth;
import ca.ulaval.glo4003.auth.domain.AuthRepository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class AuthRepositoryImplInMemory implements AuthRepository {
	private final Map<String, Auth> auths;

	public AuthRepositoryImplInMemory(Map<String, Auth> auths) {
		this.auths = auths;
	}

	@Override
	public void save(Auth auth) {
		auths.putIfAbsent(auth.getToken(), auth);
	}

	@Override
	public List<Auth> findExpiredToken(int minutes) {
		return auths.values().stream().filter(Auth::isExpired).toList();
	}

	@Override
	public Auth findAuthWithUserId(String token, String userId) {
		return Optional.ofNullable(auths.get(token)).filter(auth -> auth.getUserId().equals(userId)).orElse(null);
	}
}
