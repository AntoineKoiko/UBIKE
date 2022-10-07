package ca.ulaval.glo4003.user.api.request;

import ca.ulaval.glo4003.cipher.domain.annotation.CipherString;

public class UserLoginRequest {
	@CipherString
	private String email;
	@CipherString
	private String password;


	public UserLoginRequest(String email, String password) {
		this.email = email;
		this.password = password;
	}

	public UserLoginRequest() {
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}
