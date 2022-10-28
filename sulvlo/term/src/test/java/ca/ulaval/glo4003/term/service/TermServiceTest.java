package ca.ulaval.glo4003.term.service;

import ca.ulaval.glo4003.term.domain.Term;
import ca.ulaval.glo4003.term.domain.TermCode;
import ca.ulaval.glo4003.term.domain.TermRepository;
import ca.ulaval.glo4003.term.service.TermService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

@ExtendWith(MockitoExtension.class)
public class TermServiceTest {
    @Mock
    private TermRepository termRepository;
    @InjectMocks
    private TermService termService;

    @Test
    void givenValidTermCode_whenFetchSession_thenGetTermFromRepository() {
        //given
        TermCode termCode = Mockito.mock(TermCode.class);
        Term term = Mockito.mock(Term.class);
        //when
        Mockito.when(termRepository.findSessionBySessionCode(termCode)).thenReturn(term);
        termService.fetchSession(termCode);
        //then
        Mockito.verify(termRepository, Mockito.times(1)).findSessionBySessionCode(termCode);
    }

}