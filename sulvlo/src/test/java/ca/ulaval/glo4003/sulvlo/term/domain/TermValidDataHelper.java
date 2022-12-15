package ca.ulaval.glo4003.sulvlo.term.domain;

import java.time.LocalDate;

public class TermValidDataHelper {
    public static final Term TERM = new Term(LocalDate.now(), LocalDate.now().plusYears(1), new TermCode("H2022"));
}
