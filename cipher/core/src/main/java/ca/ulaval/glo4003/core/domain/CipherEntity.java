package ca.ulaval.glo4003.core.domain;

import ca.ulaval.glo4003.core.domain.exception.ValueNotCipheredException;

import javax.crypto.*;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Optional;

public class CipherEntity {
	private final String instance;
	private final SecretKey secretKey;
	private final Object cipherOwner;

	public CipherEntity(String instance, SecretKey secretKey, Object cipherOwner) {
		this.instance = instance;
		this.secretKey = secretKey;
		this.cipherOwner = cipherOwner;
	}

	public String getSecretKeyString() {
		return new String(secretKey.getEncoded());
	}

	public boolean isOwner(Object o) {
		return o.equals(cipherOwner);
	}

	public String deCipher(String valueToDecipher) {
		Cipher cipher = initCipher(Cipher.DECRYPT_MODE);
		return deCipherValue(cipher, valueToDecipher);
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

	private String deCipherValue(Cipher cipher, String valueToDeCipher) {
		return Optional.ofNullable(valueToDeCipher)
				.map(value -> Base64.getDecoder().decode(value))
				.map(bytes -> cipherBytes(cipher, bytes, valueToDeCipher))
				.map(resolvedValue -> new String(resolvedValue, StandardCharsets.UTF_8))
				.orElse(null);
	}

	private byte[] cipherBytes(Cipher cipher, byte[] bytes, String valueToCipher) {
		try {
			return cipher.doFinal(bytes);
		} catch (IllegalBlockSizeException | BadPaddingException e) {
			throw new ValueNotCipheredException(valueToCipher);
		}
	}

	public String cipher(String valueToCipher) {
		Cipher cipher = initCipher(Cipher.ENCRYPT_MODE);
		return cipherValue(cipher, valueToCipher);
	}

	private String cipherValue(Cipher cipher, String valueToCipher) {
		return Optional.ofNullable(valueToCipher)
				.map(value -> value.getBytes(StandardCharsets.UTF_8))
				.map(bytes -> cipherBytes(cipher, bytes, valueToCipher))
				.map(resolvedValue -> Base64.getEncoder().encodeToString(resolvedValue))
				.orElse(null);
	}
}
