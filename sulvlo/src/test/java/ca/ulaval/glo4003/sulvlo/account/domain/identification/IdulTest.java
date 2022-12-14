package ca.ulaval.glo4003.sulvlo.account.domain.identification;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class IdulTest {
    @Test
    void givenIdulWithNot5AlphabeticalCharAndOr3Number_whenNewInstance_thenAccountException() {
        //given
        String invalidIdul = "%%";
        //when
        Executable newInstance = () -> new Idul(invalidIdul);
        //then
        Assertions.assertThrows(AccountException.class, newInstance);
    }

    @Test
    void givenIdulWith5AlphabeticalCharAndOr3Number_whenNewInstance_thenIdulIsCreated() {
        //given
        String validIdul = "SEBEV000";
        //when
        Executable newInstance = () -> new Idul(validIdul);
        //then
        Assertions.assertDoesNotThrow(newInstance);
    }

}