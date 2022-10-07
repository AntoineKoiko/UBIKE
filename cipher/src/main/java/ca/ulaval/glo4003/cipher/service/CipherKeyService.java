package ca.ulaval.glo4003.cipher.service;

import ca.ulaval.glo4003.cipher.domain.CipherEntity;
import ca.ulaval.glo4003.cipher.domain.CipherEntityFactory;
import ca.ulaval.glo4003.cipher.domain.CipherOwnerRepository;
import ca.ulaval.glo4003.cipher.domain.CipherRepository;
import jakarta.ws.rs.core.MultivaluedMap;

import java.util.Optional;

public class CipherKeyService {
	private final String userIdHeader;
	private final CipherOwnerRepository cipherOwnerRepository;
	private final CipherRepository cipherRepository;
	private final CipherEntityFactory cipherEntityFactory;

	public CipherKeyService(String userIdHeader, CipherOwnerRepository cipherOwnerRepository,
	                        CipherRepository cipherRepository, CipherEntityFactory cipherEntityFactory) {
		this.userIdHeader = userIdHeader;
		this.cipherOwnerRepository = cipherOwnerRepository;
		this.cipherRepository = cipherRepository;
		this.cipherEntityFactory = cipherEntityFactory;
	}

	public CipherEntity findCipherEntityKeyById(MultivaluedMap<String, String> headers) {
		return Optional.ofNullable(headers.getFirst(userIdHeader))
				.map(cipherOwnerRepository::findById)
				.map(cipherRepository::findByOwner).orElse(null);
	}

	public String createKey(MultivaluedMap<String, String> headers) {
		return Optional.ofNullable(headers.getFirst(userIdHeader))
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
}
