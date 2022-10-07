package ca.ulaval.glo4003.sulvlo.integration.user;

import ca.ulaval.glo4003.sulvlo.integration.ServerTestIT;
import ca.ulaval.glo4003.user.api.request.UserCreationRequest;
import ca.ulaval.glo4003.user.api.request.UserLoginRequest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UserLoginTestIT extends ServerTestIT {
	private UserCreationRequest currentUser;

	public static UserLoginRequest createUserLoginRequest(String email, String pwd) {
		return new UserLoginRequest(email, pwd);
	}

	@BeforeEach
	void setUp() throws JsonProcessingException {
		currentUser = UserCreateTestIT.getUserCreationRequest();
		UserCreateTestIT.createUser(currentUser);
	}

	@Test
	void whenLogin_thenOk() throws JsonProcessingException {
		loginUser(new UserLoginRequest(currentUser.getEmail(), currentUser.getPassword())).then()
				.assertThat().statusCode(200);
	}

	public static io.restassured.response.Response loginUser(UserLoginRequest userLoginRequest)
			throws JsonProcessingException {
		return RestAssured.given()
				.header("Content-Type", "application/json")
				.port(IT_TEST_PORT)
				.body(new ObjectMapper().writeValueAsString(userLoginRequest)).post("/api/user/login");
	}

	@Test
	void whenLoginWithBadPassword_thenFail() throws JsonProcessingException {
		loginUser(new UserLoginRequest(currentUser.getEmail(), "notPwd")).then()
				.assertThat().statusCode(400);
	}

	@Test
	void whenLoginWithBadEmail_thenFail() throws JsonProcessingException {
		loginUser(new UserLoginRequest("not an email", currentUser.getPassword())).then()
				.assertThat().statusCode(400);
	}
}
