package ca.ulaval.glo4003.sulvlo.term.infra;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.term.domain.Term;
import ca.ulaval.glo4003.sulvlo.term.domain.TermCode;
import ca.ulaval.glo4003.sulvlo.term.domain.TermRepository;


import java.util.Map;

@Component(uniqueName = "termRepository")
public class TermRepositoryInMemoryImpl implements TermRepository {
	private final Map<TermCode, Term> terms;

	public TermRepositoryInMemoryImpl(@Autowired(uniqueName = "terms") Map<TermCode, Term> terms) {
		this.terms = terms;
	}

	@Override
	public Term findSessionBySessionCode(TermCode termCode) {
		return terms.get(termCode);
	}
}
