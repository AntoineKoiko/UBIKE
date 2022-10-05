package ca.ulaval.glo4003.user.api.response;

public class UserLoginResponse extends UserCreationResponse {
	private String token;

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}
}