package ca.ulaval.glo4003.auth.infra;

import ca.ulaval.glo4003.auth.domain.Auth;
import ca.ulaval.glo4003.auth.domain.AuthRepository;

import java.util.List;

public class AuthRepositoryImplInMemory implements AuthRepository {
	@Override
	public void save(Auth auth) {
		//TODO

	}

	@Override
	public List<Auth> findExpiredToken(int minutes) {
		//TODO
		return null;
	}

	@Override
	public Auth findAuthWithUserId(String token, String userId) {
		//TODO
		return null;
	}
}
