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
import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

@InjectionFactory
public class TermDataInjectionFactory {
	private static final ObjectMapper mapper = new ObjectMapper();

	/**
	 * Optional ISO date (e.g. 2022-10-01) that freezes "today" when evaluating terms. Used by the integration
	 * tests so they do not depend on the real date. Unset in production: the system clock is used.
	 */
	public static final String FIXED_DATE_PROPERTY = "sulvlo.term.fixed-date";

	@Component(uniqueName = "termClock")
	public Clock createTermClock() {
		String fixedDate = System.getProperty(FIXED_DATE_PROPERTY);
		if (fixedDate == null || fixedDate.isBlank()) {
			return Clock.systemDefaultZone();
		}
		ZoneId zone = ZoneId.systemDefault();
		return Clock.fixed(LocalDate.parse(fixedDate).atStartOfDay(zone).toInstant(), zone);
	}

	@Component(uniqueName = "terms")
	public List<Term> createTerms(@Autowired(uniqueName = "termClock") Clock termClock) {
		TermAssembler termAssembler = new TermAssembler(termClock);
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
