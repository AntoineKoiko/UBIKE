package ca.ulaval.glo4003.sulvlo.cipher.service;


import ca.ulaval.glo4003.cipher.service.CipherKeyService;
import ca.ulaval.glo4003.core.domain.CipherKeyChain;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;

@InjectionFactory
public class ServiceInjectionFactory {
	private static final String USER_ID_HEADER = "USER_ID";

	@Component(uniqueName = "cipherKeyService")
	public CipherKeyService createCipherKeyService(
			@Autowired(uniqueName = "CipherKeyChain") CipherKeyChain cipherKeyChain) {
		return new CipherKeyService(USER_ID_HEADER, cipherKeyChain);
	}
}
