package ca.ulaval.glo4003.sulvlo.infra;

import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.injection.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.passe.domain.Passe;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@InjectionFactory
public class PasseRepositoryInjectionFactory {

    @Component(uniqueName = "passes")
    public Map<UUID, Passe> createPasseData() {
        return new HashMap<>();
    }
}
