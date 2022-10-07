package ca.ulaval.glo4003.sulvlo.cipher.api;

import ca.ulaval.glo4003.cipher.api.CipherResource;
import ca.ulaval.glo4003.cipher.service.CipherKeyService;
import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;

@InjectionFactory
public class ResourceInjectionFactory {
	@Component(uniqueName = "cipherResource")
	@Register
	public CipherResource createCipherResource(
			@Autowired(uniqueName = "cipherKeyService") CipherKeyService cipherKeyService) {
		return new CipherResource(cipherKeyService);
	}
}
