package ca.ulaval.glo4003.user.infra;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.Email;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.domain.UserRepository;

import java.util.Map;

@Component(uniqueName = "userRepository")
public class UserRepositoryInMemoryImpl implements UserRepository {
	private final Map<Idul, User> users;

	public UserRepositoryInMemoryImpl(@Autowired(uniqueName = "users") Map<Idul, User> users) {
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
	public User findByIdul(Idul iDUL) {
		return users.values()
				.stream()
				.filter(user -> user.identification().getIDUL().equals(iDUL))
				.findFirst().orElse(null);
	}
}
