package ca.ulaval.glo4003.sulvlo.term;


import java.io.InputStream;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

import com.fasterxml.jackson.databind.ObjectMapper;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.term.domain.Term;
import ca.ulaval.glo4003.term.domain.TermCode;
import ca.ulaval.glo4003.term.domain.TermFactory;
import ca.ulaval.glo4003.term.infra.TermDto;

@InjectionFactory
public class TermRepositoryInjectionFactory {
	private static final ObjectMapper mapper = new ObjectMapper();

	@Component(uniqueName = "terms")
	public Map<TermCode, Term> createTerms(@Autowired(uniqueName = "termFactory") TermFactory termFactory) {
		try (InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream("sessions.json")) {
			TermDto[] termDtos = mapper.readValue(in, TermDto[].class);
			return Arrays.stream(termDtos).map(termFactory::createTerm)
					.collect(Collectors.toMap(Term::getTermCode, term -> term));
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
}
