package ca.ulaval.glo4003.sulvlo.integration.bike;

import ca.ulaval.glo4003.sulvlo.integration.ServerTestIT;
import ca.ulaval.glo4003.sulvlo.integration.user.UserCreateTestIT;
import ca.ulaval.glo4003.sulvlo.integration.user.UserLoginTestIT;
import ca.ulaval.glo4003.user.api.request.UserCreationRequest;
import ca.ulaval.glo4003.user.api.request.UserLoginRequest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class BikeAutorisationTestIT extends ServerTestIT {
	private UserCreationRequest createdUser;

	@BeforeEach
	void setup() throws JsonProcessingException {
		createdUser = UserCreateTestIT.getUserCreationRequest();
		UserCreateTestIT.createUser(createdUser);
		UserLoginTestIT.loginUser(new UserLoginRequest(createdUser.getEmail(), createdUser.getPassword()));
	}

	@Test
	@Disabled
	void whenGenerateActivationCode_thanok() throws JsonProcessingException {
		generateActivationCode().then().assertThat().statusCode(200);
	}

	public static io.restassured.response.Response generateActivationCode()
			throws JsonProcessingException {
		return RestAssured.given()
				.port(IT_TEST_PORT)
				.body(new ObjectMapper()).get("/api/bike/location/generateActivationCode");
	}

}
