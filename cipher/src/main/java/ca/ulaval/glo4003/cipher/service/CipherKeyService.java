package ca.ulaval.glo4003.cipher.service;

import jakarta.ws.rs.core.MultivaluedMap;

public class CipherKeyService {
	private final String userIdHeader;

	public CipherKeyService(String userIdHeader) {
		this.userIdHeader = userIdHeader;
	}

	public String findServerKeyById(MultivaluedMap<String, String> headers) {
		headers.getFirst(userIdHeader); //TOOD: chercher dans un repo pour la clef ayant ce id
		return "";
	}
}
