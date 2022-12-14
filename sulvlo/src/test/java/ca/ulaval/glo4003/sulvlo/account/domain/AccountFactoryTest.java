package ca.ulaval.glo4003.sulvlo.account.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Gender;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Role;
import ca.ulaval.glo4003.sulvlo.account.service.AccountCreationDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.*;

@ExtendWith(MockitoExtension.class)
class AccountFactoryTest {
    @InjectMocks
    private AccountFactory accountFactory;

    @Test
    void givenAgeLessThan1_whenCreateAccount_thenAccountException() {
        //given
        LocalDate birthDateToday = LocalDate.now();
        AccountCreationDto accountCreationDto = new AccountCreationDto(FIRST_NAME, LAST_NAME, birthDateToday, Gender.FEMALE, IDUL, EMAIL, PASSWORD, Role.CLIENT);
        //when
        Executable newInstance = () -> accountFactory.createAccount(accountCreationDto);
        //then
        Assertions.assertThrows(AccountException.class, newInstance);
    }

    @Test
    void givenAgeMoreThan130_whenCreateAccount_thenAccountException() {
        //given
        int age = 131;
        LocalDate birthDate = LocalDate.now().minusYears(age);
        AccountCreationDto accountCreationDto = new AccountCreationDto(FIRST_NAME, LAST_NAME, birthDate, Gender.FEMALE, IDUL, EMAIL, PASSWORD, Role.CLIENT);
        //when
        Executable newInstance = () -> accountFactory.createAccount(accountCreationDto);
        //then
        Assertions.assertThrows(AccountException.class, newInstance);
    }
}