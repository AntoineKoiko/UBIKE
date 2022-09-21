package ca.ulaval.glo4003.integration.user;

import ca.ulaval.glo4003.exception.api.response.ErrorExceptionResponse;
import ca.ulaval.glo4003.integration.ServerTestIT;
import ca.ulaval.glo4003.user.api.request.UserCreationRequest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class UserTestIT extends ServerTestIT {

	@Test
	@Disabled
	void whenCreateUser_thenOk() throws JsonProcessingException {
		UserCreationRequest userCreationRequest = getUserCreationRequest();

		createUser(userCreationRequest).then()
				.assertThat().statusCode(200);
	}

	@Test
	@Disabled
	void whenCreateBadUserWithEmail_thenException() throws JsonProcessingException {
		UserCreationRequest userCreationRequest = getUserCreationRequest();
		userCreationRequest.setEmail("");

		ErrorExceptionResponse errorException = createUser(userCreationRequest).as(ErrorExceptionResponse.class);

		Assertions.assertEquals("field 'email' is empty or null. Update your request.", errorException.getDescription());
	}

	private UserCreationRequest getUserCreationRequest() {
		UserCreationRequest userCreationRequest = new UserCreationRequest();
		userCreationRequest.setEmail("asdas@gmail.com");
		userCreationRequest.setBirthDate("2000-12-25");
		userCreationRequest.setFirstName("bob");
		userCreationRequest.setLastName("mighty");
		userCreationRequest.setGender("MALE");
		userCreationRequest.setiDUL("SEBEV01");
		userCreationRequest.setPassword("1234");
		return userCreationRequest;
	}

	public static io.restassured.response.Response createUser(UserCreationRequest userCreationRequest) throws JsonProcessingException {
		return RestAssured.given()
				.header("Content-Type", "application/json")
				.port(IT_TEST_PORT)
				.body(new ObjectMapper().writeValueAsString(userCreationRequest)).post("/api/user/create");
	}
}
