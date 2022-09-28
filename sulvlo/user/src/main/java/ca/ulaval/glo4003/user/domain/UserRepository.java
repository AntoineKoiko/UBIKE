package ca.ulaval.glo4003.user.domain;

import ca.ulaval.glo4003.common.domain.Email;

public interface UserRepository {
	void save(User user);

	User findByEmail(Email email);

	User findByIdul(String iDul);
}
