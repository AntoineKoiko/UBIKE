package ca.ulaval.glo4003.cipher.domain;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.UUID;

public class CipherEntityFactory {
	private static final String INSTANCE = "AES/ECB/PKCS5Padding";
	private static final String ALGO = "AES";
	private final CipherHelper cipherHelper;

	public CipherEntityFactory(CipherHelper cipherHelper) {
		this.cipherHelper = cipherHelper;
	}

	public CipherEntity createCipherEntity(Object owner) {
		SecretKey secretKey =
				new SecretKeySpec(getRandomKey(), ALGO);
		return new CipherEntity(INSTANCE, secretKey, owner, cipherHelper);
	}

	private byte[] getRandomKey() {
		return UUID.randomUUID().toString().subSequence(4, 20).toString().getBytes();
	}
}
