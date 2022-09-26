package ca.ulaval.glo4003.user.domain;

import ca.ulaval.glo4003.common.domain.Email;

public class LoginInfo {
	private final String password;
	private Email email;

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

	public boolean checkPassword(String otherPwd) {
		return this.password.equals(otherPwd);
	}
}
