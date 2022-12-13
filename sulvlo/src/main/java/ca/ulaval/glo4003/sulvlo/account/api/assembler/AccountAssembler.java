package ca.ulaval.glo4003.sulvlo.account.api.assembler;

import ca.ulaval.glo4003.common.domain.util.FieldValidationUtil;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.api.request.AccountLoginRequest;
import ca.ulaval.glo4003.sulvlo.account.api.request.ClientAccountCreationRequest;
import ca.ulaval.glo4003.sulvlo.account.api.response.AccountDetailsResponse;
import ca.ulaval.glo4003.sulvlo.account.api.response.AccountLoginResponse;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountLoginDto;
import ca.ulaval.glo4003.sulvlo.account.domain.Email;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Gender;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Role;
import ca.ulaval.glo4003.sulvlo.account.service.AccountCreationDto;
import ca.ulaval.glo4003.sulvlo.account.service.AccountDetailsDto;

import java.time.LocalDate;

@Component(uniqueName = "accountAssembler")
public class AccountAssembler {
    public AccountCreationDto toDto(ClientAccountCreationRequest clientAccountCreationRequest) {
        LocalDate birthDate = FieldValidationUtil.validateDate(clientAccountCreationRequest.getBirthDate(), "birthDate");
        String firstName =
                FieldValidationUtil.validateNotEmptyNotNullString(clientAccountCreationRequest.getFirstName(), "firstName");
        String lastName =
                FieldValidationUtil.validateNotEmptyNotNullString(clientAccountCreationRequest.getLastName(), "lastName");
        Gender gender =
                (Gender) FieldValidationUtil.validateEnum(clientAccountCreationRequest.getGender(), "gender",
                        Gender.values());
        String iDUL = FieldValidationUtil.validateNotEmptyNotNullString(clientAccountCreationRequest.getiDUL(), "iDUL");
        Email email = new Email(
                FieldValidationUtil.validateNotEmptyNotNullString(clientAccountCreationRequest.getEmail(), "email"));
        String password =
                FieldValidationUtil.validateNotEmptyNotNullString(clientAccountCreationRequest.getPassword(), "password");
        return new AccountCreationDto(firstName, lastName, birthDate, gender, new Idul(iDUL), email, password,
                Role.CLIENT);
    }

    public AccountLoginDto toDto(AccountLoginRequest accountLoginRequest) {
        Email email =
                new Email(FieldValidationUtil.validateNotEmptyNotNullString(accountLoginRequest.getEmail(), "email"));
        String password = FieldValidationUtil.validateNotEmptyNotNullString(accountLoginRequest.getPassword(), "password");
        return new AccountLoginDto(email, password);
    }

    public AccountLoginResponse toResponse(String tokenNumber) {
        AccountLoginResponse accountLoginResponse = new AccountLoginResponse();
        accountLoginResponse.setToken(tokenNumber);
        return accountLoginResponse;
    }

    public AccountDetailsResponse toResponse(AccountDetailsDto accountDetailsDto) {
        AccountDetailsResponse accountDetailsResponse = new AccountDetailsResponse();
        accountDetailsResponse.setAge(accountDetailsDto.age());
        accountDetailsResponse.setBirthDate(accountDetailsDto.birthDate().toString());
        accountDetailsResponse.setGender(accountDetailsDto.gender().name());
        accountDetailsResponse.setFirstName(accountDetailsDto.firstName());
        accountDetailsResponse.setLastName(accountDetailsDto.lastName());
        return accountDetailsResponse;
    }
}
