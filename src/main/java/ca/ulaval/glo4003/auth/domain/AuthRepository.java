package ca.ulaval.glo4003.auth.domain;

import java.util.List;

public interface AuthRepository {
	void save(Auth auth);

	List<Auth> findExpiredToken(int minutes);

	Auth findAuthWithUserId(String token, String userId);
}
