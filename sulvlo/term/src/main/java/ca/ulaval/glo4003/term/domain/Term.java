package ca.ulaval.glo4003.term.domain;

import java.time.LocalDate;

public class Term {
	private final LocalDate end;
	private final LocalDate start;
	private final TermCode termCode;

	public Term(LocalDate end, LocalDate start, TermCode termCode) {
		this.end = end;
		this.start = start;
		this.termCode = termCode;
	}

	public LocalDate getEnd() {
		return end;
	}

	public LocalDate getStart() {
		return start;
	}

	public boolean isActive() {
		return start.isBefore(LocalDate.now()) && end.isAfter(LocalDate.now());
	}

	public TermCode getTermCode() {
		return termCode;
	}
}
