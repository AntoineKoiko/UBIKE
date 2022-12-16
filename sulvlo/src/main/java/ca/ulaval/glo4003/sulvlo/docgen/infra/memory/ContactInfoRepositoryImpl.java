package ca.ulaval.glo4003.sulvlo.docgen.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.domain.ContactInfo;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationDtoDao;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationInfraDto;
import ca.ulaval.glo4003.sulvlo.docgen.domain.ContactInfoRepository;

import java.util.Optional;

@Component(uniqueName = "contactInfoRepository")
public class ContactInfoRepositoryImpl implements ContactInfoRepository {
	private final IdentificationDtoDao identificationDtoDao;

	public ContactInfoRepositoryImpl(
			@Autowired(uniqueName = "identificationDtoDao") IdentificationDtoDao identificationDtoDao) {
		this.identificationDtoDao = identificationDtoDao;
	}

	@Override
	public Optional<ContactInfo> findByAccountId(AccountId accountId) {
		return Optional.ofNullable(identificationDtoDao.findByAccountId(accountId))
				.map(IdentificationInfraDto::contactInfo);
	}
}
