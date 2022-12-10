package ca.ulaval.glo4003.sulvlo.account.domain;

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
}
