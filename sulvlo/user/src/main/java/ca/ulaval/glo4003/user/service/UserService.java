package ca.ulaval.glo4003.user.service;


import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.domain.UserFactory;
import ca.ulaval.glo4003.user.domain.UserRepository;

import java.security.InvalidParameterException;
import java.util.Optional;

@Component(uniqueName = "userService")
public class UserService {

	private final UserFactory userFactory;

	private final UserRepository userRepository;

	private final AuthTokenService authTokenService;

	public UserService(@Autowired(uniqueName = "userFactory") UserFactory userFactory,
	                   @Autowired(uniqueName = "userRepository") UserRepository userRepository,
	                   @Autowired(uniqueName = "authService") AuthTokenService authTokenService) {
		this.userFactory = userFactory;
		this.userRepository = userRepository;
		this.authTokenService = authTokenService;
	}

	public void createUser(UserCreationDto userCreationRequest) {
		User user = userFactory.createUser(userCreationRequest);
		userRepository.save(user);
	}

	public String loginUser(UserLoginDto userLoginDto) {
		return Optional.ofNullable(userRepository.findByEmail(userLoginDto.getEmail()))
				.filter(user -> user.loginInfo().checkPassword(userLoginDto.getPassword()))
				.map(authTokenService::generateToken)
				.orElseThrow(() -> new InvalidParameterException("Failed to connect"));
	}

	public User findUserByIdul(Idul idul) {
		return userRepository.findByIdul(idul);
	}
}
