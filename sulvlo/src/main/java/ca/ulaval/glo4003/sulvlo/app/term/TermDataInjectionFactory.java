package ca.ulaval.glo4003.sulvlo.app.term;


import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.sulvlo.term.domain.Term;
import ca.ulaval.glo4003.sulvlo.term.infra.TermAssembler;
import ca.ulaval.glo4003.sulvlo.term.infra.TermDto;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@InjectionFactory
public class TermDataInjectionFactory {
	private static final ObjectMapper mapper = new ObjectMapper();

	private static final TermAssembler termAssembler = new TermAssembler();

	@Component(uniqueName = "terms")
	public List<Term> createTerms() {
		try (InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream("sessions.json")) {
			TermDto[] termDtos = mapper.readValue(in, TermDto[].class);
			return Arrays.stream(termDtos)
					.map(termAssembler::toTerm)
					.collect(Collectors.toList());
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
}
