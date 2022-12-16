package ca.ulaval.glo4003.sulvlo.docgen.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.domain.ContactInfo;

import java.util.Optional;

public interface ContactInfoRepository {
	Optional<ContactInfo> findByAccountId(AccountId accountId);
}
