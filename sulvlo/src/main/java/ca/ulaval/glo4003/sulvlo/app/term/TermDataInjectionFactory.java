package ca.ulaval.glo4003.sulvlo.app.term;


import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.sulvlo.term.domain.RegisteredTerms;
import ca.ulaval.glo4003.sulvlo.term.domain.Term;
import ca.ulaval.glo4003.sulvlo.term.infra.TermAssembler;
import ca.ulaval.glo4003.sulvlo.term.infra.TermDto;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@InjectionFactory
public class TermDataInjectionFactory {
	private static final ObjectMapper mapper = new ObjectMapper();

	private static final TermAssembler termAssembler = new TermAssembler();

	@Component(uniqueName = "terms")
	public List<Term> createTerms() {
		try (InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream("sessions.json")) {
			TermDto[] termDtos = mapper.readValue(in, TermDto[].class);
			List<Term> list = new ArrayList<>();
			for (TermDto termDto : termDtos) {
				Term term = termAssembler.toTerm(termDto);
				list.add(term);
			}
			return list;
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	@Component(uniqueName = "registeredTerms")
	public RegisteredTerms createRegisteredTerms(@Autowired(uniqueName = "terms") List<Term> terms) {
		return new RegisteredTerms(terms);
	}
}
