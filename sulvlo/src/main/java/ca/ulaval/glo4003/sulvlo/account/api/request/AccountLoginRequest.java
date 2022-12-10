package ca.ulaval.glo4003.sulvlo.account.api.request;

public class AccountLoginRequest {
	private String email;
	private String password;


	public AccountLoginRequest(String email, String password) {
		this.email = email;
		this.password = password;
	}

	public AccountLoginRequest() {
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
