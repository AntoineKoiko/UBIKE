package ca.ulaval.glo4003.user.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

@ExtendWith(MockitoExtension.class)
class ContactInfoTest {

	private ContactInfo contactInfo;

	@BeforeEach
	void givenAnyContactInfo() {
		Email email = new Email("contact@email.fr");
		this.contactInfo = new ContactInfo(email, Language.FR);
	}

	@Test
	void givenContactList_whenCheckCanUse_thenTrue() {
		//Given
		List<ContactType> contactTypeList = List.of(ContactType.EMAIL);

		//then
		Assertions.assertTrue(contactInfo.canUse(contactTypeList));
	}

	@Test
	void givenWrongContactList_whenCheckCanUse_thenFalse() {
		//Given
		List<ContactType> contactTypeList = List.of(ContactType.EMAIL, ContactType.MAIL);
		//then
		Assertions.assertFalse(contactInfo.canUse(contactTypeList));
	}

	@Test
	void givenContact_whenCheckCanUse_thenTrue() {
		Assertions.assertTrue(contactInfo.canUse(ContactType.EMAIL));
	}

	@Test
	void givenWrongContact_whenCheckCanUse_thenTrue() {
		Assertions.assertFalse(contactInfo.canUse(ContactType.MAIL));
	}


}