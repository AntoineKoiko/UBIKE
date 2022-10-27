package ca.ulaval.glo4003.term.domain;

import ca.ulaval.glo4003.term.infra.TermDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class TermFactoryTest {
    @InjectMocks
    private TermFactory termFactory;

    @Test
    void givenAnyTermDto_whenCreateTerm_thenGetCorespondingterm() {
        //given
        TermDto termDto = getAnyTermDto();
        //when
        Term term = termFactory.createTerm(termDto);
        //then
        assertEquals(term.getTermCode(), new TermCode(termDto.getCode()));
    }

    @Test
    void givenInvalidStart_whenCreateTerm_thenThrowException() {
        //given
        TermDto termDto = getAnyTermDto();
        termDto.setStart("2022");
        //when
        Executable termCreationExc = () -> termFactory.createTerm(termDto);
        //then
        assertThrows(RuntimeException.class, termCreationExc);
    }

    @Test
    void givenInvalidEnd__whenCreateTerm_thenThrowException() {
        //given
        TermDto termDto = getAnyTermDto();
        termDto.setEnd("2022");
        //when
        Executable termCreationExc = () -> termFactory.createTerm(termDto);
        //then
        assertThrows(RuntimeException.class, termCreationExc);
    }

    @Test
    void givenInvalidTermCode__whenCreateTerm_thenThrowException() {
        //given
        TermDto termDto = getAnyTermDto();
        termDto.setCode("X42");
        //when
        Executable termCreationExc = () -> termFactory.createTerm(termDto);
        //then
        assertThrows(RuntimeException.class, termCreationExc);
    }

    public TermDto getAnyTermDto() {
        TermDto termDto = new TermDto();
        termDto.setStart("2022-09-03");
        termDto.setEnd("2022-12-23");
        termDto.setCode("A2022");
        return termDto;
    }

}