package ca.ulaval.glo4003.sulvlo.term.domain;

import java.time.LocalDate;

public record Term(LocalDate end, LocalDate start, TermCode termCode) {

    public boolean isActive() {
        return start.isBefore(LocalDate.now()) && end.isAfter(LocalDate.now());
    }


    public boolean isPassed() {
        return LocalDate.now().isAfter(end);
    }
}
