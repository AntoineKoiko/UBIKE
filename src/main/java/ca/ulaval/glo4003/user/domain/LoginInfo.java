package ca.ulaval.glo4003.user.domain;

import ca.ulaval.glo4003.common.data.object.Email;

public class LoginInfo {
	private Email email;
	private String password;

	public LoginInfo(Email email, String password) {
		this.email = email;
		this.password = password;
	}

	public Email getEmail() {
		return email;
	}

	public void setEmail(Email email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}
