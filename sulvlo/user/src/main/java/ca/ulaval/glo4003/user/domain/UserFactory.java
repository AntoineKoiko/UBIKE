package ca.ulaval.glo4003.user.domain;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.service.dto.UserCreationDto;

import java.security.InvalidParameterException;
import java.time.LocalDate;
import java.time.Period;

@Component(uniqueName = "userFactory")
public class UserFactory {
	private static final int MINIMAL_AGE = 1;
	private static final int MAXIMAL_AGE = 130;
	private static final Language defaultLanguage = Language.FR;

	public User createUser(UserCreationDto userCreationDto) {
		LoginInfo loginInfo = new LoginInfo(userCreationDto.email(),
				userCreationDto.password());
		Identification identification = new Identification(userCreationDto.firstName(), userCreationDto.lastName(),
				validateBirthDay(userCreationDto.birthDate()),
				userCreationDto.gender(), userCreationDto.idul(), new ContactInfo(
				userCreationDto.email(), defaultLanguage), userCreationDto.role());
		return new User(loginInfo, identification);
	}

	private LocalDate validateBirthDay(LocalDate birthDate) {
		if (Period.between(birthDate, LocalDate.now()).getYears() > MAXIMAL_AGE) {
			throw new InvalidParameterException(
					String.format("Failed to meet maximal age: %s years old", MAXIMAL_AGE));
		}
		if (Period.between(birthDate, LocalDate.now()).getYears() < MINIMAL_AGE) {
			throw new InvalidParameterException(
					String.format("Failed to meet minimum age: %s years old", MINIMAL_AGE));
		}
		return birthDate;
	}
}
