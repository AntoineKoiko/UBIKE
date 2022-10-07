package ca.ulaval.glo4003.cipher.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Field;
import java.util.Optional;

public class CipherStringField {
	private static final Logger LOGGER = LoggerFactory.getLogger(CipherStringField.class);

	private final Object entity;
	private final Field field;

	public CipherStringField(Object entity, Field field) {
		this.entity = entity;
		this.field = field;
	}

	public void deCipherField(CipherEntity cipherEntity) {
		getStringFieldValue().map(cipherEntity::deCipher).ifPresentOrElse(this::setField,
				() -> LOGGER.warn("Could no deCipher Field {}. Is it a String ?", field.getName()));
	}

	private Optional<String> getStringFieldValue() {
		field.setAccessible(true);
		return Optional.ofNullable(getFieldValue())
				.filter(String.class::isInstance)
				.map(String.class::cast);
	}

	private void setField(String cipherStringValue) {
		try {
			field.set(entity, cipherStringValue);
		} catch (IllegalAccessException e) {
			throw new RuntimeException(String.format("Couldn't set value for field %s, check access", field.getName()),
					e);
		}
	}

	private Object getFieldValue() {
		try {
			return field.get(entity);
		} catch (IllegalAccessException e) {
			throw new RuntimeException(String.format("Couldn't get value for field %s, check access", field.getName()),
					e);
		}
	}

	public void cipherField(CipherEntity cipherEntity) {
		getStringFieldValue().map(cipherEntity::cipher).ifPresentOrElse(this::setField,
				() -> LOGGER.warn("Could no cipher Field {}. Is it a String ?", field.getName()));
	}
}
