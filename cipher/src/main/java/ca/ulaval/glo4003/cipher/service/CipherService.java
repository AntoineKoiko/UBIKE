package ca.ulaval.glo4003.cipher.service;

import ca.ulaval.glo4003.cipher.domain.CipherEntity;
import ca.ulaval.glo4003.cipher.domain.CipherFieldFactory;
import ca.ulaval.glo4003.cipher.domain.CipherStringField;

import java.util.List;

public class CipherService {
	private final CipherFieldFactory cipherFieldFactory;

	public CipherService(CipherFieldFactory cipherFieldFactory) {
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
