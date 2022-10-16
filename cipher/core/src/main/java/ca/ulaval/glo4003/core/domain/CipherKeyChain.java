package ca.ulaval.glo4003.core.domain;

import java.util.Optional;

public class CipherKeyChain {
	private final CipherOwnerRepository cipherOwnerRepository;
	private final CipherRepository cipherRepository;
	private final CipherEntityFactory cipherEntityFactory;

	public CipherKeyChain(CipherOwnerRepository cipherOwnerRepository, CipherRepository cipherRepository,
	                      CipherEntityFactory cipherEntityFactory) {
		this.cipherOwnerRepository = cipherOwnerRepository;
		this.cipherRepository = cipherRepository;
		this.cipherEntityFactory = cipherEntityFactory;
	}

	public CipherEntity cipherEntityKeyById(String id) {
		return Optional.ofNullable(id)
				.map(cipherOwnerRepository::findById)
				.map(cipherRepository::findByOwner).orElse(null);
	}

	public String createKey(String id) {
		return Optional.ofNullable(id)
				.map(this::findOrCreateOwner)
				.map(this::createNewCipherEntity)
				.map(CipherEntity::getSecretKeyString)
				.orElseThrow(() -> new RuntimeException("could not create cipher key"));
	}

	private Object findOrCreateOwner(String id) {
		return Optional.ofNullable(cipherOwnerRepository.findById(id)).orElseGet(() -> cipherOwnerRepository.save(id));
	}

	private CipherEntity createNewCipherEntity(Object owner) {
		cipherRepository.deleteForOwner(owner);
		CipherEntity cipherEntity = cipherEntityFactory.createCipherEntity(owner);
		cipherRepository.save(cipherEntity);
		return cipherEntity;
	}

	public CipherEntity createCipherEntityWithTempOwner(String key) {
		return cipherEntityFactory.createCipherEntity(key);
	}
}
