package ca.ulaval.glo4003.user.service;

import ca.ulaval.glo4003.common.domain.exception.InvalidParameterErrorException;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.domain.UserFactory;
import ca.ulaval.glo4003.user.domain.UserRepository;

public class UserService {
	private final UserFactory userFactory;
	private final UserRepository userRepository;

	public UserService(UserFactory userFactory, UserRepository userRepository) {
		this.userFactory = userFactory;
		this.userRepository = userRepository;
	}

	public void createUser(UserCreationDto userCreationRequest) throws InvalidParameterErrorException {
		User user = userFactory.createUser(userCreationRequest);
		userRepository.save(user);
	}
}
