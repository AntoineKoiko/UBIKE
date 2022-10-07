package ca.ulaval.glo4003.cipher.domain;

import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

public class CipherEntity {
	private final String instance;
	private final SecretKey secretKey;
	private final Object cipherOwner;
	private final CipherHelper cipherHelper;

	public CipherEntity(String instance, SecretKey secretKey, Object cipherOwner, CipherHelper cipherHelper) {
		this.instance = instance;
		this.secretKey = secretKey;
		this.cipherOwner = cipherOwner;
		this.cipherHelper = cipherHelper;
	}

	public String getSecretKeyString() {
		return new String(secretKey.getEncoded());
	}

	public boolean isOwner(Object o) {
		return o.equals(cipherOwner);
	}

	public String deCipher(String valueToDecipher) {
		Cipher cipher = initCipher(Cipher.DECRYPT_MODE);
		return cipherHelper.deCipherValue(cipher, valueToDecipher);
	}

	private Cipher initCipher(int encryptMode) {
		try {
			Cipher cipher = Cipher.getInstance(instance);
			cipher.init(encryptMode, secretKey);
			return cipher;
		} catch (NoSuchAlgorithmException | InvalidKeyException | NoSuchPaddingException e) {
			throw new RuntimeException(e);
		}
	}

	public String cipher(String valueToCipher) {
		Cipher cipher = initCipher(Cipher.ENCRYPT_MODE);
		return cipherHelper.cipherValue(cipher, valueToCipher);
	}
}
