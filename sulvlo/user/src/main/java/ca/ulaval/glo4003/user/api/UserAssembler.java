package ca.ulaval.glo4003.user.api;

import ca.ulaval.glo4003.common.domain.util.FieldValidationUtil;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.api.request.UserCreationRequest;
import ca.ulaval.glo4003.user.api.request.UserLoginRequest;
import ca.ulaval.glo4003.user.api.response.UserCreationResponse;
import ca.ulaval.glo4003.user.api.response.UserLoginResponse;
import ca.ulaval.glo4003.user.domain.Email;
import ca.ulaval.glo4003.user.domain.Gender;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.dto.UserCreationDto;
import ca.ulaval.glo4003.user.service.dto.UserLoginDto;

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

	public UserLoginResponse toLoginResponse(User user, String token) {
		UserLoginResponse userLoginResponse = new UserLoginResponse();

		userLoginResponse.setLastName(user.identification().getLastName());
		userLoginResponse.setFirstName(user.identification().getFirstName());
		userLoginResponse.setBirthDate(user.identification().getBirthDate().toString());
		userLoginResponse.setGender(user.identification().getGender().toString());
		userLoginResponse.setAge(user.identification().computeAge());
		userLoginResponse.setiDUL(user.identification().getIDUL().getValue());
		userLoginResponse.setEmail(user.loginInfo().getEmail().toString());
		userLoginResponse.setToken(token);
		return userLoginResponse;
	}

	public UserCreationResponse toCreationResponse(User user) {
		UserCreationResponse userCreationResponse = new UserCreationResponse();

		userCreationResponse.setLastName(user.identification().getLastName());
		userCreationResponse.setFirstName(user.identification().getFirstName());
		userCreationResponse.setBirthDate(user.identification().getBirthDate().toString());
		userCreationResponse.setGender(user.identification().getGender().toString());
		userCreationResponse.setAge(user.identification().computeAge());
		userCreationResponse.setiDUL(user.identification().getIDUL().getValue());
		userCreationResponse.setEmail(user.loginInfo().getEmail().toString());
		return userCreationResponse;
	}
}
