package ca.ulaval.glo4003.integration.user;

import ca.ulaval.glo4003.health.api.response.HealthStatusResponse;
import ca.ulaval.glo4003.integration.ServerTestIT;
import ca.ulaval.glo4003.user.api.request.UserCreationRequest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

public class UserTestIT extends ServerTestIT {

	@Test
	void whenCreateUser_thenOk() throws JsonProcessingException {
		UserCreationRequest userCreationRequest = new UserCreationRequest();
		userCreationRequest.setEmail("asdas@gmail.com");
		userCreationRequest.setBirthDate("2000-12-25");
		userCreationRequest.setFirstName("bob");
		userCreationRequest.setLastName("mighty");
		userCreationRequest.setGender("MALE");
		userCreationRequest.setiDUL("SEBEV01");
		userCreationRequest.setPassword("1234");
		createUser(userCreationRequest).then().assertThat().statusCode(200);
	}

	public static io.restassured.response.Response createUser(UserCreationRequest userCreationRequest) throws JsonProcessingException {
		return RestAssured.given()
				.header("Content-Type", "application/json")
				.port(PORT)
				.body(new ObjectMapper().writeValueAsString(userCreationRequest)).post("/api/user/create");
	}
}
