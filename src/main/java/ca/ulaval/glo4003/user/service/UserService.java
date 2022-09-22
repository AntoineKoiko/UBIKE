package ca.ulaval.glo4003.user.service;

import ca.ulaval.glo4003.exception.domain.InvalidParameterErrorException;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.domain.UserFactory;
import ca.ulaval.glo4003.user.domain.UserRepository;

import java.util.Optional;

public class UserService {
	private final UserFactory userFactory;
	private final UserRepository userRepository;
	private final AuthTokenService authTokenService;

	public UserService(UserFactory userFactory, UserRepository userRepository, AuthTokenService authTokenService) {
		this.userFactory = userFactory;
		this.userRepository = userRepository;
		this.authTokenService = authTokenService;
	}

	public void createUser(UserCreationDto userCreationRequest) throws InvalidParameterErrorException {
		User user = userFactory.createUser(userCreationRequest);
		userRepository.save(user);
	}

	public String loginUser(UserLoginDto userLoginDto) throws InvalidParameterErrorException {
		return Optional.ofNullable(userRepository.findByEmail(userLoginDto.getEmail()))
				.filter(user -> user.loginInfo().checkPassword(userLoginDto.getPassword()))
				.map(authTokenService::generateToken)
				.orElseThrow(() -> new InvalidParameterErrorException("Failed to connect"));
	}
}
