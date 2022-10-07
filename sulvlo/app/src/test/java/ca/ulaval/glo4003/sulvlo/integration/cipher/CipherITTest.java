package ca.ulaval.glo4003.sulvlo.integration.cipher;

import ca.ulaval.glo4003.cipher.api.request.CipherRequest;
import ca.ulaval.glo4003.cipher.api.request.DeCipherRequest;
import ca.ulaval.glo4003.cipher.api.response.CipherValueResponse;
import ca.ulaval.glo4003.cipher.api.response.DeCipherValueResponse;
import ca.ulaval.glo4003.cipher.api.response.KeyResponse;
import ca.ulaval.glo4003.sulvlo.integration.ServerTestIT;
import ca.ulaval.glo4003.sulvlo.integration.user.UserCreateTestIT;
import ca.ulaval.glo4003.user.api.request.UserCreationRequest;
import ca.ulaval.glo4003.user.api.response.UserCreationResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static ca.ulaval.glo4003.sulvlo.integration.user.UserCreateTestIT.createUser;

public class CipherITTest extends ServerTestIT {
	private static final String USER_ID_HEADER = "USER_ID";

	private UserCreationRequest userCreationRequest;
	private KeyResponse keyResponse;

	@BeforeEach
	void setUp() {
		userCreationRequest = UserCreateTestIT.getUserCreationRequest();
		keyResponse = createCipherKey(userCreationRequest.getiDUL()).as(KeyResponse.class);
	}

	public static io.restassured.response.Response createCipherKey(String userId) {
		return RestAssured.given()
				.header("Content-Type", "application/json")
				.header(USER_ID_HEADER, userId)
				.port(IT_TEST_PORT)
				.get("/api/cipher/create/AES");
	}

	@Test
	void whenCreateUser_thenOk() throws JsonProcessingException {
		String notCryptedEmail = userCreationRequest.getEmail();
		String pwd = cipherAESValue(keyResponse.getKey(), userCreationRequest.getPassword());
		String email = cipherAESValue(keyResponse.getKey(), notCryptedEmail);
		userCreationRequest.setPassword(pwd);
		userCreationRequest.setEmail(email);

		UserCreationResponse userCreationResponse = createUser(userCreationRequest).as(UserCreationResponse.class);

		Assertions.assertEquals(notCryptedEmail,
				deCipherAESValue(keyResponse.getKey(), userCreationResponse.getEmail()));
	}

	public static String cipherAESValue(String key, String value) throws JsonProcessingException {
		CipherRequest cipherRequest = new CipherRequest();
		cipherRequest.setValueToCipher(value);
		cipherRequest.setKey(key);
		return RestAssured.given()
				.header("Content-Type", "application/json")
				.port(IT_TEST_PORT)
				.body(new ObjectMapper().writeValueAsString(cipherRequest))
				.get("/api/cipher/help/cipher/AES").as(CipherValueResponse.class).getCipherValue();
	}

	public static String deCipherAESValue(String key, String value) throws JsonProcessingException {
		DeCipherRequest cipherRequest = new DeCipherRequest();
		cipherRequest.setValueToDeCipher(value);
		cipherRequest.setKey(key);
		return RestAssured.given()
				.header("Content-Type", "application/json")
				.port(IT_TEST_PORT)
				.body(new ObjectMapper().writeValueAsString(cipherRequest))
				.get("/api/cipher/help/decipher/AES").as(DeCipherValueResponse.class).getDeCipherValue();
	}
}
