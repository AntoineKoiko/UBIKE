package ca.ulaval.glo4003.sulvlo.term.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.junit.jupiter.MockitoExtension;

import java.security.InvalidParameterException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class RegisteredTermsTest {
	private List<Term> terms;
	private RegisteredTerms registeredTerms;

	@BeforeEach
	void setUp() {
		terms = new ArrayList<>();
		registeredTerms = new RegisteredTerms(terms);
	}

	@Test
	void givenTermCodeNotRegisted_whenFetchTerm_thenInvalidParameterException() throws TermValidationException {
		//given
		TermCode termCode = new TermCode("A2022");
		//when
		Executable fetchterm = () -> registeredTerms.fetchTerm(termCode);
		//then
		Assertions.assertThrows(InvalidParameterException.class, fetchterm);
	}

	@Test
	void givenTermCodeRegisted_whenFetchTerm_thenRegisteredTripIsRetrieved() throws TermValidationException {
		//given
		TermCode termCode = new TermCode("A2022");
		Term term = new Term(LocalDate.now(), LocalDate.now(), termCode);
		terms.add(term);
		//when
		Term fetchTerm = registeredTerms.fetchTerm(termCode);
		//then
		Assertions.assertEquals(term, fetchTerm);
	}
}