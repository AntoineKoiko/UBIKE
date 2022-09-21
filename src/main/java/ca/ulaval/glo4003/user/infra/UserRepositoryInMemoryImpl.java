package ca.ulaval.glo4003.user.infra;

import ca.ulaval.glo4003.common.domain.Email;
import ca.ulaval.glo4003.health.domain.HealthStatus;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.domain.UserRepository;

import java.util.Map;

public class UserRepositoryInMemoryImpl implements UserRepository {

	private final Map<String, User> users;

	public UserRepositoryInMemoryImpl(Map<String, User> users) {
		this.users = users;
	}

	@Override
	public void save(User user) {
		users.putIfAbsent(user.identification().getIDUL(), user);
	}

	@Override
	public User findByEmail(Email email) {
		return users.values()
				.stream()
				.filter(user -> user.loginInfo().getEmail().equals(email))
				.findFirst().orElse(null);
	}

	@Override
	public HealthStatus checkStatus() {
		return HealthStatus.UP;
	}
}
