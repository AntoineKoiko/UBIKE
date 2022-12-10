package ca.ulaval.glo4003.sulvlo.term.domain;

public interface TermRepository {
	Term findSessionBySessionCode(TermCode termCode);
}
