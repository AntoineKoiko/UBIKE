package ca.ulaval.glo4003.sulvlo.pass.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WhitePass implements Pass {
    private static final Logger LOGGER = LoggerFactory.getLogger(WhitePass.class);
    private final String passNumber;

    public WhitePass(String passNumber) {
        this.passNumber = passNumber;
    }

    @Override
    public boolean isValid() {
        return true;
    }

    @Override
    public void use(PassUsageDto passUsageDto) {
        LOGGER.info("Tech used pass for {} {}", passUsageDto.duration(), passUsageDto.timeUnit().name());
    }

    @Override
    public String getPassNumber() {
        return passNumber;
    }
}
