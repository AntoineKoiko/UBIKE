package ca.ulaval.glo4003.core.domain;

import java.util.List;

public class CipherMapper {
	private final CipherFieldFactory cipherFieldFactory;

	public CipherMapper(CipherFieldFactory cipherFieldFactory) {
		this.cipherFieldFactory = cipherFieldFactory;
	}

	public void cipher(Object entity, CipherEntity cipherEntity) {
		List<CipherStringField> cipherFields = cipherFieldFactory.createCipherField(entity);
		cipherFields.forEach(cipherField -> cipherField.cipherField(cipherEntity));
	}

	public void deCipher(Object entity, CipherEntity cipherEntity) {
		List<CipherStringField> cipherFields = cipherFieldFactory.createCipherField(entity);
		cipherFields.forEach(cipherField -> cipherField.deCipherField(cipherEntity));
	}
}
