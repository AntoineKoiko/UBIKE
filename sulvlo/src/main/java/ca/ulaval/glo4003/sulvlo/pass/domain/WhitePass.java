package ca.ulaval.glo4003.sulvlo.pass.domain;

import ca.ulaval.glo4003.sulvlo.term.domain.Term;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public record WhitePass(String passNumber) implements Pass {
    private static final Logger LOGGER = LoggerFactory.getLogger(WhitePass.class);

    @Override
    public boolean isValid() {
        return true;
    }

    @Override
    public void use(PassUsageDto passUsageDto) {
        LOGGER.info("Tech used pass for {} {}", passUsageDto.duration(), passUsageDto.timeUnit().name());
    }

    @Override
    public boolean isValidFor(Term term) {
        return true;
    }
}
