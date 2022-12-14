package ca.ulaval.glo4003.sulvlo.account.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class EmailTest {

    @Test
    void givenEmailWithNoDomainAndSubdomain_whenNewInstance_thenAccountException() {
        //given
        String invalidEmail = "%%";
        //when
        Executable newInstance = () -> new Email(invalidEmail);
        //then
        Assertions.assertThrows(AccountException.class, newInstance);
    }

    @Test
    void givenEmailWithDomainAndSubdomain_whenNewInstance_thenEmailIsCreated() {
        //given
        String validEmail = "asd@asd.ca";
        //when
        Executable newInstance = () -> new Email(validEmail);
        //then
        Assertions.assertDoesNotThrow(newInstance);
    }

}