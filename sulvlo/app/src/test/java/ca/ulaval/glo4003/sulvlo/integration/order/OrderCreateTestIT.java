package ca.ulaval.glo4003.sulvlo.integration.order;

import ca.ulaval.glo4003.bike.api.request.PassCreationRequest;
import ca.ulaval.glo4003.order.api.request.OrderCreationRequest;
import ca.ulaval.glo4003.sulvlo.integration.ServerTestIT;
import ca.ulaval.glo4003.user.api.request.UserCreationRequest;
import ca.ulaval.glo4003.user.api.response.UserLoginResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import jakarta.ws.rs.core.HttpHeaders;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static ca.ulaval.glo4003.sulvlo.integration.user.UserCreateTestIT.createUser;
import static ca.ulaval.glo4003.sulvlo.integration.user.UserCreateTestIT.getUserCreationRequest;
import static ca.ulaval.glo4003.sulvlo.integration.user.UserLoginTestIT.createUserLoginRequest;
import static ca.ulaval.glo4003.sulvlo.integration.user.UserLoginTestIT.loginUser;

public class OrderCreateTestIT extends ServerTestIT {
	private static final String USER_ID_HEADER = "USER_ID";
	private String userId;
	private String token;

	@BeforeEach
	void setUp() throws JsonProcessingException {
		UserCreationRequest userCreationRequest = getUserCreationRequest();
		userId = userCreationRequest.getiDUL();
		createUser(userCreationRequest);
		Response response =
				loginUser(createUserLoginRequest(userCreationRequest.getEmail(), userCreationRequest.getPassword()));
		token = response.as(UserLoginResponse.class).getToken();
	}

	@Test
	void givenUser_whenCreatePasseOrder_thenPasseOrderIsOK() throws JsonProcessingException {
		PassCreationRequest passCreationRequest = getPassCreationRequest();

		createPassOrder(passCreationRequest, userId, token).then().statusCode(200);
	}

	public static PassCreationRequest getPassCreationRequest() {
		PassCreationRequest userCreationRequest = new PassCreationRequest();
		userCreationRequest.setForUserId("SEBEV");
		userCreationRequest.setFrequency("UNLIMITED");
		userCreationRequest.setBillingType("AFTER_EACH_USE");
		userCreationRequest.setTerm("A2022");
		userCreationRequest.setPassTimeDuration("OPTION_10_MINUTES");
		return userCreationRequest;
	}

	public static io.restassured.response.Response createPassOrder(PassCreationRequest passCreationRequest,
	                                                               String userId, String token)
			throws JsonProcessingException {
		OrderCreationRequest orderCreationRequest = new OrderCreationRequest();
		orderCreationRequest.setBuyableItemRequests(List.of(passCreationRequest));
		return RestAssured.given()
				.header("Content-Type", "application/json")
				.header(USER_ID_HEADER, userId)
				.header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
				.port(IT_TEST_PORT)
				.body(new ObjectMapper().writeValueAsString(orderCreationRequest)).post("/api/order/create");
	}
}
