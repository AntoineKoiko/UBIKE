package ca.ulaval.glo4003.user.domain;

import ca.ulaval.glo4003.common.domain.util.DateUtil;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.service.dto.UserCreationDto;

import java.security.InvalidParameterException;
import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

@Component(uniqueName = "userFactory")
public class UserFactory {
	private static final int MINIMAL_AGE = 1;
	private static final int MAXIMAL_AGE = 130;
	private final UserRepository userRepository;

	public UserFactory(@Autowired(uniqueName = "userRepository") UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public User createUser(UserCreationDto userCreationDto) {
		LoginInfo loginInfo = new LoginInfo(validateEmailDuplicate(userCreationDto.email()),
				userCreationDto.password());
		Identification identification = new Identification(userCreationDto.firstName(), userCreationDto.lastName(),
				validateBirthDay(userCreationDto.birthDate()),
				userCreationDto.gender(), validateIdulDuplicate(userCreationDto.idul()), new ContactInfo(
				userCreationDto.email(), Language.FR)); //TODO exposer le language dans la ressource UserRessource.java
		return new User(loginInfo, identification);
	}

	private Email validateEmailDuplicate(Email email) {
		if (Objects.nonNull(userRepository.findByEmail(email))) {
			throw new InvalidParameterException(String.format("Email is already used: %s", email.toString()));
		}
		return email;
	}

	private LocalDate validateBirthDay(LocalDate birthDate) {
		if (Period.between(birthDate, DateUtil.getUtcNow().toLocalDate()).getYears() > MAXIMAL_AGE) {
			throw new InvalidParameterException(
					String.format("Failed to meet maximal age: %s years old", MAXIMAL_AGE));
		}
		if (Period.between(birthDate, DateUtil.getUtcNow().toLocalDate()).getYears() < MINIMAL_AGE) {
			throw new InvalidParameterException(
					String.format("Failed to meet minimum age: %s years old", MINIMAL_AGE));
		}
		return birthDate;
	}

	private Idul validateIdulDuplicate(Idul idul) {
		if (Objects.nonNull(userRepository.findByIdul(idul))) {
			throw new InvalidParameterException((String.format("IDul is already used: %s", idul)));
		}
		return idul;
	}
}
