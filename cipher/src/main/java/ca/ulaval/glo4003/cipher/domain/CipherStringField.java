package ca.ulaval.glo4003.cipher.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.util.Optional;

public class CipherStringField {
	private static final Logger LOGGER = LoggerFactory.getLogger(CipherStringField.class);

	private final Object entity;
	private final Field field;

	public CipherStringField(Object entity, Field field) {
		this.entity = entity;
		this.field = field;
	}

	public void deCipherField(Cipher cipher, SecretKey secretKey) throws InvalidKeyException {
		cipher.init(Cipher.DECRYPT_MODE, secretKey);
		setFieldValueUsingCipher(cipher);
	}

	private void setFieldValueUsingCipher(Cipher cipher) {
		Optional.ofNullable(getFieldValue())
				.filter(String.class::isInstance)
				.map(String.class::cast)
				.map(String::getBytes)
				.map(bytes -> cipherBytes(cipher, bytes))
				.map(bytes -> new String(bytes, StandardCharsets.UTF_8))
				.ifPresentOrElse(this::setField,
						() -> LOGGER.warn("Could no cipher Field {}. Is it a String ?", field.getName()));
	}

	private Object getFieldValue() {
		try {
			return field.get(entity);
		} catch (IllegalAccessException e) {
			throw new RuntimeException(e);
		}
	}

	private byte[] cipherBytes(Cipher cipher, byte[] bytes) {
		try {
			return cipher.doFinal(bytes);
		} catch (IllegalBlockSizeException e) {
			throw new RuntimeException(e);
		} catch (BadPaddingException e) {
			throw new RuntimeException(e);
		}
	}

	private void setField(String cipherStringValue) {
		try {
			field.set(entity, cipherStringValue);
		} catch (IllegalAccessException e) {
			throw new RuntimeException(e);
		}
	}

	public void cipherField(Cipher cipher, SecretKey secretKey) throws InvalidKeyException {
		cipher.init(Cipher.ENCRYPT_MODE, secretKey);
		setFieldValueUsingCipher(cipher);
	}
}
