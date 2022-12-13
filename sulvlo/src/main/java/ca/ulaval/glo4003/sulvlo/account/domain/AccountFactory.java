package ca.ulaval.glo4003.sulvlo.account.domain;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Identification;
import ca.ulaval.glo4003.sulvlo.account.service.AccountCreationDto;

import java.security.InvalidParameterException;
import java.time.LocalDate;
import java.time.Period;
import java.util.Optional;

@Component(uniqueName = "accountFactory")
public class AccountFactory {
    private static final int MINIMAL_AGE = 1;
    private static final int MAXIMAL_AGE = 130;
    private final LoginTokenFactory loginTokenFactory;

    public AccountFactory(@Autowired(uniqueName = "loginTokenFactory") LoginTokenFactory loginTokenFactory) {
        this.loginTokenFactory = loginTokenFactory;
    }

    public Account createAccount(AccountCreationDto accountCreationDto) {
        Credentials credentials = new Credentials(accountCreationDto.password(), accountCreationDto.email(),
                loginTokenFactory, Optional.empty());

        Identification identification = new Identification(accountCreationDto.firstName(), accountCreationDto.lastName(),
                validateBirthDay(accountCreationDto.birthDate()),
                accountCreationDto.gender(), accountCreationDto.idul(),
                new ContactInfo(accountCreationDto.email()), accountCreationDto.role());

        return new Account(identification, credentials);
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
