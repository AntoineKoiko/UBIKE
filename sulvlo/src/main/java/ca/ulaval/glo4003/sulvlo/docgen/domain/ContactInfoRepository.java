package ca.ulaval.glo4003.sulvlo.docgen.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.ContactInfo;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

import java.util.Optional;

public interface ContactInfoRepository {
    Optional<ContactInfo> findByIdul(Idul idul);
}
