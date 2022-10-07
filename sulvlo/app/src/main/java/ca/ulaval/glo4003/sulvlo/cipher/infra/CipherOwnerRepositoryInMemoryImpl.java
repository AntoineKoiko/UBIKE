package ca.ulaval.glo4003.sulvlo.cipher.infra;

import ca.ulaval.glo4003.cipher.domain.CipherOwnerRepository;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.Idul;

import java.util.List;

@Component(uniqueName = "cipherOwnerRepository")
public class CipherOwnerRepositoryInMemoryImpl implements CipherOwnerRepository {
	private final List<Idul> idulsCiphers;


	public CipherOwnerRepositoryInMemoryImpl(@Autowired(uniqueName = "idulsCiphers") List<Idul> idulsCiphers) {
		this.idulsCiphers = idulsCiphers;
	}

	@Override
	public Object findById(String id) {
		return idulsCiphers.stream().filter(idul -> idul.getValue().equals(id)).findFirst().orElse(null);
	}

	@Override
	public Object save(String id) {
		Idul idul = new Idul(id);
		idulsCiphers.add(idul);
		return idul;
	}
}
