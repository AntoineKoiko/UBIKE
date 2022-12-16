package ca.ulaval.glo4003.sulvlo.docgen.infra.memory;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.domain.ContactInfo;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationDtoDao;
import ca.ulaval.glo4003.sulvlo.account.infra.memory.IdentificationDaoImpl;
import ca.ulaval.glo4003.sulvlo.docgen.domain.ContactInfoRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Optional;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.getAccountId;

@ExtendWith(MockitoExtension.class)
class ContactInfoRepositoryMemorySmokeTest {
	private ContactInfoRepository contactInfoRepository;

	@BeforeEach
	void setup() {
		IdentificationDtoDao identificationDtoDao = new IdentificationDaoImpl(new ArrayList<>());
		contactInfoRepository = new ContactInfoRepositoryImpl(identificationDtoDao);
	}

	@Test
	void givenIdulWithNoContactInfo_whenFindByIdul_thenEmptyResult() {
		//given
		AccountId accountId = getAccountId();
		//when
		Optional<ContactInfo> contactInfo = contactInfoRepository.findByAccountId(accountId);
		//then
		Assertions.assertTrue(contactInfo.isEmpty());
	}

}