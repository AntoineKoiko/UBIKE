package ca.ulaval.glo4003.sulvlo.domain;

import ca.ulaval.glo4003.term.domain.Term;
import ca.ulaval.glo4003.term.domain.TermCode;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
public class TermTest {

    @Test
    void givenInRangeDate_whenCheckigIsActive_thenIsActive() {
        //given
        LocalDate start = LocalDate.now().minusDays(2);
        LocalDate end = LocalDate.now().plusDays(2);
        Term term = new Term(end, start, new TermCode("A2022"));
        //when
        boolean active = term.isActive();
        //then
        assertTrue(active);
    }

    @Test
    void givenOutOfRangeDate_whenCheckigIsActive_thenIsNotActive() {
        //given
        LocalDate start = LocalDate.now().minusDays(4);
        LocalDate end = LocalDate.now().minusDays(2);
        Term term = new Term(end, start, new TermCode("A2022"));
        //when
        boolean active = term.isActive();
        //then
        assertFalse(active);
    }
}
