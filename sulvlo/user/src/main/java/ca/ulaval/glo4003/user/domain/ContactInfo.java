package ca.ulaval.glo4003.user.domain;

import java.util.List;
import java.util.Optional;

public class ContactInfo {
	private Email email;

	public ContactInfo(Email email) {
		this.email = email;
	}

	public Email getEmail() {
		return email;
	}

	public void setEmail(Email email) {
		this.email = email;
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
