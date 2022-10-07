package ca.ulaval.glo4003.cipher.domain;

public interface CipherRepository {
	CipherEntity findByOwner(Object owner);

	void deleteForOwner(Object owner);

	void save(CipherEntity cipherEntity);
}
