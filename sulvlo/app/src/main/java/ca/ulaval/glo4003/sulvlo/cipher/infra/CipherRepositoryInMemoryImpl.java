package ca.ulaval.glo4003.sulvlo.cipher.infra;

import ca.ulaval.glo4003.cipher.domain.CipherEntity;
import ca.ulaval.glo4003.cipher.domain.CipherRepository;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

import java.util.List;
import java.util.Optional;

@Component(uniqueName = "cipherRepository")
public class CipherRepositoryInMemoryImpl implements CipherRepository {
	private final List<CipherEntity> cipherEntities;

	public CipherRepositoryInMemoryImpl(@Autowired(uniqueName = "cipherEntities") List<CipherEntity> cipherEntities) {
		this.cipherEntities = cipherEntities;
	}

	@Override
	public CipherEntity findByOwner(Object owner) {
		return cipherEntities.stream().filter(cipherEntity -> cipherEntity.isOwner(owner)).findFirst().orElse(null);
	}

	@Override
	public void deleteForOwner(Object owner) {
		Optional.ofNullable(findByOwner(owner)).ifPresent(cipherEntities::remove);
	}

	@Override
	public void save(CipherEntity cipherEntity) {
		cipherEntities.add(cipherEntity);
	}
}
