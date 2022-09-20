package ca.ulaval.glo4003.user.domain.factory;

import ca.ulaval.glo4003.common.util.DateUtil;
import ca.ulaval.glo4003.common.data.object.Email;
import ca.ulaval.glo4003.user.domain.Identification;
import ca.ulaval.glo4003.user.domain.LoginInfo;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.domain.persitence.UserRepository;
import ca.ulaval.glo4003.user.service.UserCreationDto;

import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

public class UserFactory {
	private static final int MINIMAL_AGE = 1;
	private final UserRepository userRepository;

	public UserFactory(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public User createUser(UserCreationDto userCreationDto) {
		LoginInfo loginInfo = new LoginInfo(validateEmailDuplicate(userCreationDto.email()),
				userCreationDto.password());
		Identification identification = new Identification(userCreationDto.firstName(), userCreationDto.lastName(),
				validateBirthDay(userCreationDto.birthDate()),
				userCreationDto.gender(), userCreationDto.iDUL());
		return new User(loginInfo, identification);
	}

	private LocalDate validateBirthDay(LocalDate birthDate) {
		if (Period.between(birthDate, DateUtil.getUtcNow().toLocalDate()).getYears() < MINIMAL_AGE) {
			throw new RuntimeException();
		}
		return birthDate;
	}

	private Email validateEmailDuplicate(Email email) {
		if (Objects.nonNull(userRepository.findByEmail(email))) {
			throw new RuntimeException();
		}
		return email;
	}
}
