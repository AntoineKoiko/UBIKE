package ca.ulaval.glo4003.user.api;

import ca.ulaval.glo4003.common.domain.util.FieldValidationUtil;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.api.request.UserCreationRequest;
import ca.ulaval.glo4003.user.api.request.UserLoginRequest;
import ca.ulaval.glo4003.user.domain.Email;
import ca.ulaval.glo4003.user.domain.Gender;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.service.UserCreationDto;
import ca.ulaval.glo4003.user.service.UserLoginDto;

import java.time.LocalDate;

@Component(uniqueName = "userAssembler")
public class UserAssembler {
	public UserCreationDto toDto(UserCreationRequest userCreationRequest) {
		LocalDate birthDate = FieldValidationUtil.validateDate(userCreationRequest.getBirthDate(), "birthDate");
		String firstName =
				FieldValidationUtil.validateNotEmptyNotNullString(userCreationRequest.getFirstName(), "firstName");
		String lastName =
				FieldValidationUtil.validateNotEmptyNotNullString(userCreationRequest.getLastName(), "lastName");
		Gender gender =
				(Gender) FieldValidationUtil.validateEnum(userCreationRequest.getGender(), "gender",
						Gender.values());
		String iDUL = FieldValidationUtil.validateNotEmptyNotNullString(userCreationRequest.getiDUL(), "iDUL");
		Email email = new Email(
				FieldValidationUtil.validateNotEmptyNotNullString(userCreationRequest.getEmail(), "email"));
		String password =
				FieldValidationUtil.validateNotEmptyNotNullString(userCreationRequest.getPassword(), "password");
		return new UserCreationDto(firstName, lastName, birthDate, gender, new Idul(iDUL), email, password);
	}

	public UserLoginDto toDto(UserLoginRequest userLoginRequest) {
		Email email =
				new Email(FieldValidationUtil.validateNotEmptyNotNullString(userLoginRequest.getEmail(), "email"));
		String password = FieldValidationUtil.validateNotEmptyNotNullString(userLoginRequest.getPassword(), "password");
		return new UserLoginDto(email, password);
	}
}
