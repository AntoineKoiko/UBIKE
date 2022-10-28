package ca.ulaval.glo4003.term.infra;

import ca.ulaval.glo4003.term.domain.Term;
import ca.ulaval.glo4003.term.domain.TermCode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class TermRepositoryInMemoryImplTest {
    private TermRepositoryInMemoryImpl termRepositoryInMemory;
    private Map<TermCode, Term> terms;

    @BeforeEach
    void setup() {
        terms = new HashMap<>();
        termRepositoryInMemory = new TermRepositoryInMemoryImpl(terms);
    }

    @Test
    void givenTermCode_wehnFindingBySessionCode_tehnGetTerm() {
        //given
        TermCode termCode = Mockito.mock(TermCode.class);
        Term term = Mockito.mock(Term.class);
        terms.put(termCode, term);
        //when
        Term foundTerm = termRepositoryInMemory.findSessionBySessionCode(termCode);
        //then
        assertEquals(foundTerm, term);
    }

}