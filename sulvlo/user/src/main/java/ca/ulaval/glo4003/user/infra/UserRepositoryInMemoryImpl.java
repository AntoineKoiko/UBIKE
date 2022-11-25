package ca.ulaval.glo4003.user.infra;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.*;

import java.security.InvalidParameterException;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Component(uniqueName = "userRepository")
public class UserRepositoryInMemoryImpl implements UserRepository {
	private final Map<Idul, User> users;

	public UserRepositoryInMemoryImpl(@Autowired(uniqueName = "users") Map<Idul, User> users) {
		this.users = users;
	}

	@Override
	public void save(User user) {
		validateEmailDuplicate(user);
		validateIdulDuplicate(user);
		users.putIfAbsent(user.identification().getIDUL(), user);
	}

	private void validateEmailDuplicate(User user) {
		if (Objects.nonNull(findByEmail(user.identification().getContactInfo().getEmail()))) {
			throw new InvalidParameterException(String.format("Email is already used: %s",
					user.identification().getContactInfo().getEmail().toString()));
		}
	}

	private void validateIdulDuplicate(User user) {
		if (Objects.nonNull(findByIdul(user.identification().getIDUL()))) {
			throw new InvalidParameterException((String.format("IDul is already used: %s",
					user.identification().getIDUL())));
		}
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

	@Override
	public List<User> findByRole(Role role) {
		return users.values().stream().filter(user -> user.identification().getRole().equals(role)).toList();
	}
}
