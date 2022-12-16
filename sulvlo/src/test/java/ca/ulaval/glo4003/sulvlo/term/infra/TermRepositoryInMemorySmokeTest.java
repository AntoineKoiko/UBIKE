package ca.ulaval.glo4003.sulvlo.term.infra;

import ca.ulaval.glo4003.sulvlo.term.domain.Term;
import ca.ulaval.glo4003.sulvlo.term.domain.TermCode;
import ca.ulaval.glo4003.sulvlo.term.domain.TermValidationException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

class TermRepositoryInMemorySmokeTest {
	private TermRepositoryInMemoryImpl termRepositoryInMemoryImpl;

	@BeforeEach
	void setUpInMemoryTermRepository() throws TermValidationException {
		List<Term> terms = new ArrayList<>();
		terms.add(new Term(LocalDate.parse("2022-09-06"), LocalDate.parse("2022-12-16"), new TermCode("A2022")));
		termRepositoryInMemoryImpl = new TermRepositoryInMemoryImpl(terms);
	}

	@Test
	void givenTermCodePresentInRepository_whenFindSessionBySessionCode_thenTermIsReturn()
			throws TermValidationException {
		//given
		TermCode termCode = new TermCode("A2022");
		//when
		Term term = termRepositoryInMemoryImpl.findSessionBySessionCode(termCode).get();
		//then
		Assertions.assertEquals(term.termCode(), termCode);
	}
}