package ca.ulaval.glo4003.user.domain;

import java.util.List;

public interface UserRepository {
	void save(User user);

	User findByEmail(Email email);

	User findByIdul(Idul iDul);

	List<User> findByRole(Role role);
}
