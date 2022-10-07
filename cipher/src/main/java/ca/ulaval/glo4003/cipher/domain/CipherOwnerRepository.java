package ca.ulaval.glo4003.cipher.domain;

public interface CipherOwnerRepository {
	Object findById(String id);

	Object save(String id);
}
