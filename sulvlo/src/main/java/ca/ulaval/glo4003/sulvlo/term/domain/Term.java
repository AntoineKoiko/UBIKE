package ca.ulaval.glo4003.sulvlo.term.domain;

import java.time.Clock;
import java.time.LocalDate;

public record Term(LocalDate end, LocalDate start, TermCode termCode, Clock clock) {

    public Term(LocalDate end, LocalDate start, TermCode termCode) {
        this(end, start, termCode, Clock.systemDefaultZone());
    }

    public boolean isActive() {
        LocalDate today = LocalDate.now(clock);
        return start.isBefore(today) && end.isAfter(today);
    }

    public boolean isPassed() {
        return LocalDate.now(clock).isAfter(end);
    }
}
