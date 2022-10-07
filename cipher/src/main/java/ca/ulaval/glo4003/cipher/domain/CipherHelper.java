package ca.ulaval.glo4003.cipher.domain;

import ca.ulaval.glo4003.cipher.domain.exception.ValueNotCipheredException;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Optional;

public class CipherHelper {
	public String deCipherValue(Cipher cipher, String valueToDeCipher) {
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


	public String cipherValue(Cipher cipher, String valueToCipher) {
		return Optional.ofNullable(valueToCipher)
				.map(value -> value.getBytes(StandardCharsets.UTF_8))
				.map(bytes -> cipherBytes(cipher, bytes, valueToCipher))
				.map(resolvedValue -> Base64.getEncoder().encodeToString(resolvedValue))
				.orElse(null);
	}
}
