package ca.ulaval.glo4003.user.api.response;

public class UserLoginResponse {
	private String token;
	private String iDUL;

	public String getiDUL() {
		return iDUL;
	}

	public void setiDUL(String iDUL) {
		this.iDUL = iDUL;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}
}