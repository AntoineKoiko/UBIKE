package ca.ulaval.glo4003.core.domain;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.UUID;

public class CipherEntityFactory {
	private static final String INSTANCE = "AES/ECB/PKCS5Padding";
	private static final String ALGO = "AES";

	public CipherEntity createCipherEntity(Object owner) {
		SecretKey secretKey =
				new SecretKeySpec(getRandomKey(), ALGO);
		return new CipherEntity(INSTANCE, secretKey, owner);
	}

	private byte[] getRandomKey() {
		return UUID.randomUUID().toString().subSequence(4, 20).toString().getBytes();
	}

	public CipherEntity createCipherEntity(String key) {
		SecretKey secretKey =
				new SecretKeySpec(key.getBytes(), ALGO);
		return new CipherEntity(INSTANCE, secretKey, "tempOwner");
	}
}
