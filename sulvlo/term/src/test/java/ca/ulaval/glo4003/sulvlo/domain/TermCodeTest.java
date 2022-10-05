package ca.ulaval.glo4003.sulvlo.domain;

import ca.ulaval.glo4003.term.domain.TermCode;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Executable;
import java.time.Year;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class TermCodeTest {

    @Test
    void givenValidCode_whenGettingYear_thenparsedYear() {
        //given
        TermCode termCode = new TermCode("A2022");
        //when
        Year year = termCode.getYear();
        //then
        assertEquals("2022", year.toString());
    }
}
