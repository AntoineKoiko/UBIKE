package ca.ulaval.glo4003.sulvlo.term.domain;

import java.security.InvalidParameterException;
import java.util.List;

public class RegisteredTerms {
	private final List<Term> terms;

	public RegisteredTerms(List<Term> terms) {
		this.terms = terms;
	}

	public Term fetchTerm(TermCode termCode) {
		return terms.stream().filter(term -> term.termCode().equals(termCode)).findFirst()
				.orElseThrow(() -> new InvalidParameterException("This session is not available"));
	}

}
