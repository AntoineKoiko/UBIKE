package ca.ulaval.glo4003.sulvlo.cipher.domain;


import ca.ulaval.glo4003.core.domain.*;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;

@InjectionFactory
public class DomainInjectionFactory {

	@Component(uniqueName = "cipherMapper")
	public CipherMapper createCipherMapper(
			@Autowired(uniqueName = "cipherFieldFactory") CipherFieldFactory cipherFieldFactory) {
		return new CipherMapper(cipherFieldFactory);
	}

	@Component(uniqueName = "CipherKeyChain")
	public CipherKeyChain createCipherKeyChain(
			@Autowired(uniqueName = "cipherOwnerRepository") CipherOwnerRepository cipherOwnerRepository,
			@Autowired(uniqueName = "cipherRepository") CipherRepository cipherRepository,
			@Autowired(uniqueName = "cipherEntityFactory") CipherEntityFactory cipherEntityFactory) {
		return new CipherKeyChain(cipherOwnerRepository, cipherRepository, cipherEntityFactory);
	}

	@Component(uniqueName = "cipherEntityFactory")
	public CipherEntityFactory createCipherEntityFactory() {
		return new CipherEntityFactory();
	}

	@Component(uniqueName = "cipherFieldFactory")
	public CipherFieldFactory createCipherFieldFactory() {
		return new CipherFieldFactory();
	}
}
