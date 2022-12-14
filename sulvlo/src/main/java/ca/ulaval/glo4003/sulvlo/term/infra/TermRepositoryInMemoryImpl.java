package ca.ulaval.glo4003.sulvlo.term.infra;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.term.domain.Term;
import ca.ulaval.glo4003.sulvlo.term.domain.TermCode;
import ca.ulaval.glo4003.sulvlo.term.domain.TermRepository;

import java.util.List;
import java.util.Optional;

@Component(uniqueName = "termRepository")
public class TermRepositoryInMemoryImpl implements TermRepository {
    private final List<Term> terms;

    public TermRepositoryInMemoryImpl(@Autowired(uniqueName = "terms") List<Term> terms) {
        this.terms = terms;
    }

    @Override
    public Optional<Term> findSessionBySessionCode(TermCode termCode) {
        return terms.stream().filter(term -> term.termCode().equals(termCode)).findFirst();
    }
}
