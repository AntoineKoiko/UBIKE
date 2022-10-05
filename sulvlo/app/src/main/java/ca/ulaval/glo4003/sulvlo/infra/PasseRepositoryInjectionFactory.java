package ca.ulaval.glo4003.sulvlo.infra;


import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.passe.domain.Passe;

import java.util.HashMap;
import java.util.Map;

@InjectionFactory
public class PasseRepositoryInjectionFactory {

	@Component(uniqueName = "passes")
	public Map<String, Passe> createPasseData() {
		return new HashMap<>();
	}
}
