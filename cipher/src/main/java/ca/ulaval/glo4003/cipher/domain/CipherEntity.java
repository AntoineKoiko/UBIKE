package ca.ulaval.glo4003.cipher.domain;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

public class CipherEntity {
	private final Cipher cipher;
	private final SecretKey secretKey;

	private final Object cipherOwner;

	public CipherEntity(Cipher cipher, SecretKey secretKey, Object cipherOwner) {
		this.cipher = cipher;
		this.secretKey = secretKey;
		this.cipherOwner = cipherOwner;
	}

	public String getSecretKeyString() {
		return new String(secretKey.getEncoded(), StandardCharsets.UTF_8);
	}

	public boolean isOwner(Object o) {
		return o.equals(cipherOwner);
	}
}
