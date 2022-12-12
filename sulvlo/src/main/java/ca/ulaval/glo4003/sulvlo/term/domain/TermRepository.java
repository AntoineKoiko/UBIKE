package ca.ulaval.glo4003.sulvlo.term.domain;

import java.util.Optional;

public interface TermRepository {
	Optional<Term> findSessionBySessionCode(TermCode termCode);
}
