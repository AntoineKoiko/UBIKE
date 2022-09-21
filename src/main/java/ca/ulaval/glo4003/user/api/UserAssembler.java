package ca.ulaval.glo4003.user.api;

import ca.ulaval.glo4003.common.domain.exception.InvalidParameterErrorException;
import ca.ulaval.glo4003.user.api.request.UserCreationRequest;
import ca.ulaval.glo4003.common.domain.Email;
import ca.ulaval.glo4003.user.domain.Gender;
import ca.ulaval.glo4003.user.service.UserCreationDto;

import java.time.LocalDate;

import static ca.ulaval.glo4003.common.util.FieldValidationUtil.*;

public class UserAssembler {
	public UserCreationDto toDto(UserCreationRequest userCreationRequest) throws InvalidParameterErrorException {
		LocalDate birthDate = validateDate(userCreationRequest.getBirthDate(), "birthDate");
		String firstName = validateNotEmptyNotNullString(userCreationRequest.getFirstName(), "firstName");
		String lastName = validateNotEmptyNotNullString(userCreationRequest.getLastName(), "lastName");
		Gender gender = (Gender) validateEnum(userCreationRequest.getGender(), "gender", Gender.values());
		String iDUL = validateNotEmptyNotNullString(userCreationRequest.getiDUL(), "iDUL");
		Email email = new Email(validateNotEmptyNotNullString(userCreationRequest.getEmail(), "email"));
		String password = validateNotEmptyNotNullString(userCreationRequest.getPassword(), "password");
		return new UserCreationDto(firstName, lastName, birthDate, gender, iDUL, email, password);
	}
}
