package ca.ulaval.glo4003.cipher_memory.domain;

import ca.ulaval.glo4003.core.domain.CipherMapper;
import ca.ulaval.glo4003.memory_infra.domain.entity.Entity;
import ca.ulaval.glo4003.memory_infra.domain.entity.EntityFactory;
import ca.ulaval.glo4003.memory_infra.domain.relation.EntityRelationFactory;

public class CipheredEntityFactory extends EntityFactory {
	private final CipherMapper cipherMapper;

	public CipheredEntityFactory(EntityRelationFactory entityRelationFactory, CipherMapper cipherMapper) {
		super(entityRelationFactory);
		this.cipherMapper = cipherMapper;
	}

	@Override
	public Entity createEntity(Object instance) {
		Entity entity = super.createEntity(instance);
		return new CipheredEntity(entity, cipherMapper);
	}
}
