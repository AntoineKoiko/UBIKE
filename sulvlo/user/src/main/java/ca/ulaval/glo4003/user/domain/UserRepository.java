package ca.ulaval.glo4003.user.domain;

public interface UserRepository {
	void save(User user);

	User findByEmail(Email email);

	User findByIdul(String iDul);
}
