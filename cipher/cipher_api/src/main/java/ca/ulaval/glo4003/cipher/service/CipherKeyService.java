package ca.ulaval.glo4003.cipher.service;


import ca.ulaval.glo4003.core.domain.CipherEntity;
import ca.ulaval.glo4003.core.domain.CipherKeyChain;
import jakarta.ws.rs.core.MultivaluedMap;

import java.util.Optional;

public class CipherKeyService {
	private final String userIdHeader;
	private final CipherKeyChain cipherKeyChain;

	public CipherKeyService(String userIdHeader, CipherKeyChain cipherKeyChain) {
		this.userIdHeader = userIdHeader;
		this.cipherKeyChain = cipherKeyChain;
	}

	public CipherEntity findCipherEntityKeyById(MultivaluedMap<String, String> headers) {
		return Optional.ofNullable(headers.getFirst(userIdHeader))
				.map(cipherKeyChain::cipherEntityKeyById).orElse(null);
	}

	public String createKey(MultivaluedMap<String, String> headers) {
		return Optional.ofNullable(headers.getFirst(userIdHeader))
				.map(cipherKeyChain::createKey)
				.orElseThrow(() -> new RuntimeException("could not create cipher key"));
	}


	public CipherEntity createCipherEntityWithTempOwner(String key) {
		return cipherKeyChain.createCipherEntityWithTempOwner(key);
	}
}
