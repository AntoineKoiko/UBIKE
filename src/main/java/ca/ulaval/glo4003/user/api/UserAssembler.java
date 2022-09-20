package ca.ulaval.glo4003.user.api;

import ca.ulaval.glo4003.user.api.request.UserCreationRequest;
import ca.ulaval.glo4003.common.data.object.Email;
import ca.ulaval.glo4003.user.domain.Gender;
import ca.ulaval.glo4003.user.service.UserCreationDto;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class UserAssembler {
	public UserCreationDto toDto(UserCreationRequest userCreationRequest) {
		LocalDate birthDate = Optional.ofNullable(userCreationRequest.getBirthDate()).map(value -> LocalDate.parse(value, DateTimeFormatter.ISO_LOCAL_DATE)).orElseThrow(RuntimeException::new);
		String firstName = Optional.ofNullable(userCreationRequest.getFirstName()).filter(value -> !value.isBlank()).orElseThrow(RuntimeException::new);
		String lastName = Optional.ofNullable(userCreationRequest.getLastName()).filter(value -> !value.isBlank()).orElseThrow(RuntimeException::new);
		Gender gender = Optional.ofNullable(userCreationRequest.getGender()).map(Gender::valueOf).orElseThrow(RuntimeException::new);
		String iDUL = Optional.ofNullable(userCreationRequest.getiDUL()).orElseThrow(RuntimeException::new);
		Email email = Optional.ofNullable(userCreationRequest.getEmail()).map(Email::new).orElseThrow(RuntimeException::new);
		String password = Optional.ofNullable(userCreationRequest.getPassword()).filter(value -> !value.isBlank()).orElseThrow(RuntimeException::new);
		return new UserCreationDto(firstName, lastName, birthDate, gender, iDUL, email, password);
	}
}
