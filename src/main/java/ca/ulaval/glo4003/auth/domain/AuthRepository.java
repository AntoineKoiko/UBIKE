package ca.ulaval.glo4003.auth.domain;

public interface AuthRepository {
	void save(Auth auth);

	Auth findAuthWithUserId(String token, String userId);
}
