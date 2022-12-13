package ca.ulaval.glo4003.sulvlo.docgen.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.ContactInfo;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationDao;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationInfraDto;
import ca.ulaval.glo4003.sulvlo.docgen.domain.ContactInfoRepository;

import java.util.Optional;

@Component(uniqueName = "contactInfoRepository")
public class ContactInfoRepositoryImpl implements ContactInfoRepository {
    private final IdentificationDao identificationDao;

    public ContactInfoRepositoryImpl(@Autowired(uniqueName = "identificationDao") IdentificationDao identificationDao) {
        this.identificationDao = identificationDao;
    }

    @Override
    public Optional<ContactInfo> findByIdul(Idul idul) {
        return Optional.ofNullable(identificationDao.findByIdul(idul))
                .map(IdentificationInfraDto::contactInfo);
    }
}
