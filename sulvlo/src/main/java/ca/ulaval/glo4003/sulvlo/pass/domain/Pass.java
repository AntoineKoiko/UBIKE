package ca.ulaval.glo4003.sulvlo.pass.domain;

public interface Pass {
    boolean isValid();
    void use(PassUsageDto passUsageDto);

    String getPassNumber();
}
