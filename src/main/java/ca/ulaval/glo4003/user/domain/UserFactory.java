package ca.ulaval.glo4003.user.domain;

import ca.ulaval.glo4003.common.domain.Email;
import ca.ulaval.glo4003.common.domain.util.DateUtil;
import ca.ulaval.glo4003.exception.domain.InvalidParameterErrorException;
import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.user.service.UserCreationDto;

import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

@Component(uniqueName = "userFactory")
public class UserFactory {
	private static final int MINIMAL_AGE = 1;
	private final UserRepository userRepository;

	public UserFactory(@Autowired(uniqueName = "userRepository") UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public User createUser(UserCreationDto userCreationDto) throws InvalidParameterErrorException {
		LoginInfo loginInfo = new LoginInfo(validateEmailDuplicate(userCreationDto.email()),
				userCreationDto.password());
		Identification identification = new Identification(userCreationDto.firstName(), userCreationDto.lastName(),
				validateBirthDay(userCreationDto.birthDate()),
				userCreationDto.gender(), userCreationDto.iDUL());
		return new User(loginInfo, identification);
	}

	private Email validateEmailDuplicate(Email email) throws InvalidParameterErrorException {
		if (Objects.nonNull(userRepository.findByEmail(email))) {
			throw new InvalidParameterErrorException(String.format("Email is already used: %s", email.toString()));
		}
		return email;
	}

	private LocalDate validateBirthDay(LocalDate birthDate) throws InvalidParameterErrorException {
		if (Period.between(birthDate, DateUtil.getUtcNow().toLocalDate()).getYears() < MINIMAL_AGE) {
			throw new InvalidParameterErrorException(
					String.format("Failed to meet minimum age: %s years old", MINIMAL_AGE));
		}
		return birthDate;
	}
}
