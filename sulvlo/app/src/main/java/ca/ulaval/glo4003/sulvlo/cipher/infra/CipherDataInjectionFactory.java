package ca.ulaval.glo4003.sulvlo.cipher.infra;

import ca.ulaval.glo4003.cipher.domain.CipherEntity;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.user.domain.Idul;

import java.util.ArrayList;
import java.util.List;

@InjectionFactory
public class CipherDataInjectionFactory {
	@Component(uniqueName = "cipherEntities")
	public List<CipherEntity> createCipherEntities() {
		return new ArrayList<>();
	}

	@Component(uniqueName = "idulsCiphers")
	public List<Idul> createIdulsCiphers() {
		return new ArrayList<>();
	}
}
