package ca.ulaval.glo4003.sulvlo.account.domain.identification;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountException;
import ca.ulaval.glo4003.sulvlo.account.domain.ContactInfo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.*;

@ExtendWith(MockitoExtension.class)
class IdentificationTest {


    private Identification getValidIdentification() {
        return new Identification(FIRST_NAME, LAST_NAME,
                BIRTH_DATE,
                Gender.FEMALE, IDUL,
                new ContactInfo(EMAIL), Role.TECH);
    }

    @Test
    void givenSameIdentification_whenCompare_thenIdentificationAreTheSame() {
        //given
        Identification identification = getValidIdentification();

        Identification otherIdentification = getValidIdentification();
        //when
        boolean compare = identification.compare(otherIdentification);
        //then
        Assertions.assertTrue(compare);
    }

    @Test
    void givenDifferentIdentificationIdul_whenCompare_thenIdentificationAreNotTheSame() {
        //given
        Identification identification = getValidIdentification();
        String otherIdul = "SEBEV01";

        Identification otherIdentification = new Identification(FIRST_NAME, LAST_NAME,
                BIRTH_DATE, Gender.FEMALE, new Idul(otherIdul),
                new ContactInfo(EMAIL), Role.TECH);
        //when
        boolean compare = identification.compare(otherIdentification);
        //then
        Assertions.assertFalse(compare);
    }

    @Test
    void givenBirthDateMinusYears_whenComputeAge_thenAgeIsDifference() {
        //given
        int expectedAge = 20;
        Identification identification = new Identification(FIRST_NAME, LAST_NAME,
                LocalDate.now().minusYears(expectedAge), Gender.FEMALE, IDUL,
                new ContactInfo(EMAIL), Role.TECH);

        //when
        int age = identification.computeAge();
        //then
        Assertions.assertEquals(expectedAge, age);
    }

    @Test
    void givenFirstNameWithSpecialChar_whenNewInstance_thenAccountException() {
        //given
        String invalidName = "%%";
        //when
        Executable newInstance = () -> new Identification(invalidName, LAST_NAME, BIRTH_DATE, Gender.FEMALE, IDUL,
                new ContactInfo(EMAIL), Role.TECH);
        //then
        Assertions.assertThrows(AccountException.class, newInstance);
    }

    @Test
    void givenLastNameWithSpecialChar_whenNewInstance_thenAccountException() {
        //given
        String invalidName = "%%";
        //when
        Executable newInstance = () -> new Identification(FIRST_NAME, invalidName, BIRTH_DATE, Gender.FEMALE, IDUL,
                new ContactInfo(EMAIL), Role.TECH);
        //then
        Assertions.assertThrows(AccountException.class, newInstance);
    }
}