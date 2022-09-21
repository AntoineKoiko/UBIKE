package ca.ulaval.glo4003.integration.user;

import ca.ulaval.glo4003.integration.ServerTestIT;
import ca.ulaval.glo4003.user.api.request.UserCreationRequest;
import ca.ulaval.glo4003.user.api.request.UserLoginRequest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import jakarta.ws.rs.core.HttpHeaders;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static ca.ulaval.glo4003.integration.user.UserCreateTestIT.createUser;
import static ca.ulaval.glo4003.integration.user.UserCreateTestIT.getUserCreationRequest;

public class UserLoginTestIT extends ServerTestIT {
	private UserCreationRequest currentUser;

	@BeforeEach
	void setUp() throws JsonProcessingException {
		currentUser = getUserCreationRequest();
		createUser(currentUser);
	}

	@Test
	void whenLogin_thenOk() throws JsonProcessingException {
		loginUser(new UserLoginRequest(currentUser.getEmail(), currentUser.getPassword())).then()
				.assertThat().statusCode(200);
	}

	@Test
	void whenLoginWithBadPassword_thenFail() throws JsonProcessingException {
		loginUser(new UserLoginRequest(currentUser.getEmail(), "notPwd")).then()
				.assertThat().statusCode(422);
	}

	@Test
	void whenLoginWithBadEmail_thenFail() throws JsonProcessingException {
		loginUser(new UserLoginRequest("not an email", currentUser.getPassword())).then()
				.assertThat().statusCode(422);
	}

	public static io.restassured.response.Response loginUser(UserLoginRequest userLoginRequest) throws JsonProcessingException {
		return RestAssured.given()
				.header("Content-Type", "application/json")
				.port(IT_TEST_PORT)
				.body(new ObjectMapper().writeValueAsString(userLoginRequest)).post("/api/user/login");
	}
}
