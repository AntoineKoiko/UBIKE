package ca.ulaval.glo4003.sulvlo.account.api.assembler;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.api.request.AccountLoginRequest;
import ca.ulaval.glo4003.sulvlo.account.api.request.ClientAccountCreationRequest;
import ca.ulaval.glo4003.sulvlo.account.api.response.AccountDetailsResponse;
import ca.ulaval.glo4003.sulvlo.account.api.response.AccountIdResponse;
import ca.ulaval.glo4003.sulvlo.account.api.response.AccountLoginResponse;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountException;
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
	public AccountCreationDto toDto(ClientAccountCreationRequest clientAccountCreationRequest) throws AccountException {
		LocalDate birthDate = clientAccountCreationRequest.getBirthDate();
		String firstName = clientAccountCreationRequest.getFirstName();
		String lastName = clientAccountCreationRequest.getLastName();
		Gender gender = clientAccountCreationRequest.getGender();
		Idul iDUL = new Idul(clientAccountCreationRequest.getiDUL());
		Email email = new Email(clientAccountCreationRequest.getEmail());
		String password =
				clientAccountCreationRequest.getPassword();
		return new AccountCreationDto(firstName, lastName, birthDate, gender, iDUL, email, password,
				Role.CLIENT);
	}

	public AccountLoginDto toDto(AccountLoginRequest accountLoginRequest) throws AccountException {
		Email email =
				new Email(accountLoginRequest.getEmail());
		String password = accountLoginRequest.getPassword();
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

	public AccountIdResponse toAccountIdResponse(String accountId) {
		AccountIdResponse accountIdResponse = new AccountIdResponse();
		accountIdResponse.setAccoundId(accountId);
		return accountIdResponse;
	}
}
