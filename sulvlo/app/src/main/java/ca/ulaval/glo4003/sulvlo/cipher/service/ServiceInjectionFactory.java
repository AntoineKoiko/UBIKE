package ca.ulaval.glo4003.sulvlo.cipher.service;

import ca.ulaval.glo4003.cipher.domain.CipherEntityFactory;
import ca.ulaval.glo4003.cipher.domain.CipherFieldFactory;
import ca.ulaval.glo4003.cipher.domain.CipherOwnerRepository;
import ca.ulaval.glo4003.cipher.domain.CipherRepository;
import ca.ulaval.glo4003.cipher.service.CipherKeyService;
import ca.ulaval.glo4003.cipher.service.CipherService;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;

@InjectionFactory
public class ServiceInjectionFactory {
	private static final String USER_ID_HEADER = "USER_ID";

	@Component(uniqueName = "cipherKeyService")
	public CipherKeyService createCipherKeyService(
			@Autowired(uniqueName = "cipherOwnerRepository") CipherOwnerRepository cipherOwnerRepository,
			@Autowired(uniqueName = "cipherRepository") CipherRepository cipherRepository,
			@Autowired(uniqueName = "cipherEntityFactory") CipherEntityFactory cipherEntityFactory) {
		return new CipherKeyService(USER_ID_HEADER, cipherOwnerRepository, cipherRepository, cipherEntityFactory);
	}

	@Component(uniqueName = "cipherService")
	public CipherService cipherService(
			@Autowired(uniqueName = "cipherFieldFactory") CipherFieldFactory cipherFieldFactory) {
		return new CipherService(cipherFieldFactory);
	}
}
