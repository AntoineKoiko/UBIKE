package ca.ulaval.glo4003.cipher.domain;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public class CipherEntityFactory {
	private static final String INSTANCE = "AES/ECB/PKCS5Padding";
	private final CipherHelper cipherHelper;

	public CipherEntityFactory(CipherHelper cipherHelper) {
		this.cipherHelper = cipherHelper;
	}

	public CipherEntity createCipherEntity(Object owner) {
		SecretKey secretKey = new SecretKeySpec("thisisa128bitkey".getBytes(), "AES");
		return new CipherEntity(INSTANCE, secretKey, owner, cipherHelper);
	}
}
