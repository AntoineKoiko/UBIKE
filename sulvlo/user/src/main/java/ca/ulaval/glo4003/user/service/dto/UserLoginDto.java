package ca.ulaval.glo4003.user.service.dto;

import ca.ulaval.glo4003.user.domain.Email;

public class UserLoginDto {

	private final Email email;
	private final String password;

	public UserLoginDto(Email email, String password) {
		this.email = email;
		this.password = password;
	}

	public Email getEmail() {
		return email;
	}

	public String getPassword() {
		return password;
	}
}
