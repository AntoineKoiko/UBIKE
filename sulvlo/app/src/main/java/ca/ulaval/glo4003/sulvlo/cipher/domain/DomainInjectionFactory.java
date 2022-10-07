package ca.ulaval.glo4003.sulvlo.cipher.domain;

import ca.ulaval.glo4003.cipher.domain.CipherEntityFactory;
import ca.ulaval.glo4003.cipher.domain.CipherFieldFactory;
import ca.ulaval.glo4003.cipher.domain.CipherHelper;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;

@InjectionFactory
public class DomainInjectionFactory {
	@Component(uniqueName = "cipherHelper")
	public CipherHelper createCipherHelper() {
		return new CipherHelper();
	}

	@Component(uniqueName = "cipherEntityFactory")
	public CipherEntityFactory createCipherEntityFactory(
			@Autowired(uniqueName = "cipherHelper") CipherHelper cipherHelper) {
		return new CipherEntityFactory(cipherHelper);
	}

	@Component(uniqueName = "cipherFieldFactory")
	public CipherFieldFactory createCipherFieldFactory() {
		return new CipherFieldFactory();
	}
}
