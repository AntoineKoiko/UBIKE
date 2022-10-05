package ca.ulaval.glo4003.user.domain;

import ca.ulaval.glo4003.common.domain.Email;

import java.util.List;
import java.util.Optional;

public class ContactInfo {
	private Language language;
	private Email email;

	public ContactInfo(Email email, Language language) {
		this.email = email;
		this.language = language;
	}

	public Email getEmail() {
		return email;
	}

	public void setEmail(Email email) {
		this.email = email;
	}

	public Language getLanguage() {
		return language;
	}

	public void setLanguage(Language language) {
		this.language = language;
	}

	public boolean canUse(List<ContactType> contactTypes) {
		return Optional.ofNullable(email)
				.filter(value -> contactTypes.contains(ContactType.EMAIL))
				.filter(value -> contactTypes.size() == 1)
				.isPresent();
	}

	public boolean canUse(ContactType contactType) {
		return Optional.ofNullable(email).filter(value -> contactType.equals(ContactType.EMAIL)).isPresent();
	}
}
