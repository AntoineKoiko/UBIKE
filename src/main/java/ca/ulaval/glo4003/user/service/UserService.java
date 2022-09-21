package ca.ulaval.glo4003.user.service;

import ca.ulaval.glo4003.auth.service.AuthService;
import ca.ulaval.glo4003.exception.domain.InvalidParameterErrorException;
import ca.ulaval.glo4003.user.domain.Identification;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.domain.UserFactory;
import ca.ulaval.glo4003.user.domain.UserRepository;

import java.util.Optional;
import java.util.UUID;

public class UserService {
	private final UserFactory userFactory;
	private final UserRepository userRepository;
	private final AuthService authService;

	public UserService(UserFactory userFactory, UserRepository userRepository, AuthService authService) {
		this.userFactory = userFactory;
		this.userRepository = userRepository;
		this.authService = authService;
	}

	public void createUser(UserCreationDto userCreationRequest) throws InvalidParameterErrorException {
		User user = userFactory.createUser(userCreationRequest);
		userRepository.save(user);
	}

	public String loginUser(UserLoginDto userLoginDto) throws InvalidParameterErrorException {
		return Optional.ofNullable(userRepository.findByEmail(userLoginDto.getEmail()))
				.filter(user -> user.loginInfo().getPassword().equals(userLoginDto.getPassword()))
				.map(User::identification).map(Identification::getIDUL)
				.map(authService::generateToken).orElseThrow(() -> new InvalidParameterErrorException("Failed to connect"));
	}
}
