package ca.ulaval.glo4003.user.infra;

import ca.ulaval.glo4003.common.domain.Email;
import ca.ulaval.glo4003.injection.domain.Component;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.domain.UserRepository;

import java.util.HashMap;
import java.util.Map;

@Component
public class UserRepositoryInMemoryImpl implements UserRepository {

	private final Map<String, User> users = new HashMap<>();
	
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
}
