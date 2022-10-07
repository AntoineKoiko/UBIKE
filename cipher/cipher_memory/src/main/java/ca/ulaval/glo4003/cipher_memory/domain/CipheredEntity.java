package ca.ulaval.glo4003.cipher_memory.domain;

import ca.ulaval.glo4003.core.domain.CipherEntity;
import ca.ulaval.glo4003.core.domain.CipherMapper;
import ca.ulaval.glo4003.memory_infra.domain.entity.Entity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CipheredEntity extends Entity {
	private static final Logger LOGGER = LoggerFactory.getLogger(CipheredEntity.class);

	private final CipherMapper cipherMapper;
	private boolean isCiphered;

	public CipheredEntity(Entity entity, CipherMapper cipherMapper) {
		super(entity);
		this.cipherMapper = cipherMapper;
		isCiphered = false;
	}

	public void cipherEntity(CipherEntity cipherEntity) {
		if (!isCiphered) {
			cipherMapper.cipher(this.getInstance(), cipherEntity);
			isCiphered = true;
		} else {
			LOGGER.warn("trying to cipher, ciphered entity");
		}
	}

	public void deCipherEntity(CipherEntity cipherEntity) {
		if (isCiphered) {
			cipherMapper.deCipher(this.getInstance(), cipherEntity);
			isCiphered = false;
		} else {
			LOGGER.warn("trying to deCipher, un-ciphered entity");
		}
	}
}
