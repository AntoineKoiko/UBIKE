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
		//When
		Boolean ret = contactInfo.canUse(contactTypeList);
		//Then
		Assertions.assertTrue(ret);
	}

	@Test
	void givenWrongContactList_whenCheckCanUse_thenFalse() {
		//Given
		List<ContactType> contactTypeList = List.of(ContactType.EMAIL, ContactType.MAIL);
		//When
		Boolean ret = contactInfo.canUse(contactTypeList);
		//then
		Assertions.assertFalse(ret);
	}

	@Test
	void givenContact_whenCheckCanUse_thenTrue() {
		//Given
		ContactType type = ContactType.EMAIL;
		//When
		Boolean ret = contactInfo.canUse(type);
		//Then
		Assertions.assertTrue(ret);
	}

	@Test
	void givenWrongContact_whenCheckCanUse_thenTrue() {
		//Given
		ContactType type = ContactType.MAIL;
		//When
		Boolean ret = contactInfo.canUse(type);
		//Then
		Assertions.assertFalse(ret);
	}

}