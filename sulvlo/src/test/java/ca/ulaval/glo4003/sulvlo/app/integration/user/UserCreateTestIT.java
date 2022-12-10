package ca.ulaval.glo4003.sulvlo.app.integration.user;

import ca.ulaval.glo4003.exception.api.response.ErrorExceptionResponse;
import ca.ulaval.glo4003.sulvlo.account.api.request.ClientAccountCreationRequest;
import ca.ulaval.glo4003.sulvlo.app.integration.ServerTestIT;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class UserCreateTestIT extends ServerTestIT {

	@Test
	void whenCreateUser_thenOk() throws JsonProcessingException {
		ClientAccountCreationRequest clientAccountCreationRequest = getUserCreationRequest();

		createUser(clientAccountCreationRequest).then()
				.assertThat().statusCode(200);
	}

	public static ClientAccountCreationRequest getUserCreationRequest() {
		ClientAccountCreationRequest clientAccountCreationRequest = new ClientAccountCreationRequest();
		clientAccountCreationRequest.setEmail("asdas@gmail.com");
		clientAccountCreationRequest.setBirthDate("2000-12-25");
		clientAccountCreationRequest.setFirstName("bob");
		clientAccountCreationRequest.setLastName("mighty");
		clientAccountCreationRequest.setGender("MALE");
		clientAccountCreationRequest.setiDUL("SEBEV01");
		clientAccountCreationRequest.setPassword("1234");
		return clientAccountCreationRequest;
	}

	public static io.restassured.response.Response createUser(ClientAccountCreationRequest clientAccountCreationRequest)
			throws JsonProcessingException {
		return RestAssured.given()
				.header("Content-Type", "application/json")
				.port(IT_TEST_PORT)
				.body(new ObjectMapper().writeValueAsString(clientAccountCreationRequest)).post("/api/account/create");
	}

	@Test
	void whenCreateBadUserWithEmail_thenException() throws JsonProcessingException {
		ClientAccountCreationRequest userCreationRequest = getUserCreationRequest();
		userCreationRequest.setEmail("");

		ErrorExceptionResponse errorException = createUser(userCreationRequest).as(ErrorExceptionResponse.class);

		Assertions.assertEquals("field 'email' is empty or null. Update your request.",
				errorException.getDescription());
	}

	@Test
	void whenCreateDuplicateAccount_thenException() throws JsonProcessingException {
		createUser(getUserCreationRequest());
		ErrorExceptionResponse errorException = createUser(getUserCreationRequest()).as(ErrorExceptionResponse.class);

		Assertions.assertEquals("Duplicate account found !",
				errorException.getDescription());
	}
}
