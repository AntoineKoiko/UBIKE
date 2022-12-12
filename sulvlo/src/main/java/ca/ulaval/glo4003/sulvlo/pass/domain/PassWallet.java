package ca.ulaval.glo4003.sulvlo.pass.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.term.domain.Term;

import java.util.List;

public class PassWallet{
    private final List<Pass> passes;
    public final Idul idul;

    public PassWallet(List<Pass> passes, Idul idul) {
        this.passes = passes;
        this.idul = idul;
    }

    public Idul getIdul() {
        return idul;
    }

    public boolean hasValidPass() {
        return passes.stream().anyMatch(Pass::isValid);
    }

    public boolean hasValidPassFor(Term term) {
        return passes.stream().anyMatch(pass -> pass.isValidFor(term));
    }

    public void addPass(List<Pass> passes) {
        this.passes.addAll(passes);
    }

    public void useValidPass(PassUsageDto passUsageDto) {
        passes.stream().filter(Pass::isValid).findFirst().ifPresent(pass -> pass.use(passUsageDto));
    }

    public List<Pass> getPasses() {
        return passes;
    }
}
