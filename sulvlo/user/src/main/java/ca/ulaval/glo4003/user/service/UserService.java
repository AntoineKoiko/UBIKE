package ca.ulaval.glo4003.user.service;


import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.*;
import ca.ulaval.glo4003.user.service.dto.UserCreationDto;
import ca.ulaval.glo4003.user.service.dto.UserLoginDto;

import java.security.InvalidParameterException;
import java.util.List;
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

	public User createUser(UserCreationDto userCreationRequest) {
		User user = userFactory.createUser(userCreationRequest);
		userRepository.save(user);
		return user;
	}

	public String loginUser(UserLoginDto userLoginDto) {
		return Optional.ofNullable(userRepository.findByEmail(userLoginDto.getEmail()))
				.filter(user -> user.loginInfo().checkPassword(userLoginDto.getPassword()))
				.map(authTokenService::generateToken)
				.orElseThrow(() -> new InvalidParameterException("Failed to connect"));
	}

	public Boolean isTechnician(Idul idul) {
		User user = userRepository.findByIdul(idul);

		if (user == null) {
			throw new InvalidParameterException("Cannot find user: wrong idul");
		}
		return user.identification().getRole() == Role.TECH;
	}

	public User findUserByIdul(Idul idul) {
		return userRepository.findByIdul(idul);
	}

	public User findUserByEmail(Email email) {
		return userRepository.findByEmail(email);
	}

	public List<User> findAllTechnicien() {
		return userRepository.findByRole(Role.TECH);
	}
}
