package ca.ulaval.glo4003.sulvlo.integration.bike;

import ca.ulaval.glo4003.bike.infra.ActivationRepository;
import ca.ulaval.glo4003.exception.api.response.ErrorExceptionResponse;
import ca.ulaval.glo4003.order.api.response.NewOrderResponse;
import ca.ulaval.glo4003.payment.api.response.NewPaymentResponse;
import ca.ulaval.glo4003.sulvlo.integration.ServerTestIT;
import ca.ulaval.glo4003.sulvlo.integration.user.UserCreateTestIT;
import ca.ulaval.glo4003.sulvlo.integration.user.UserLoginTestIT;
import ca.ulaval.glo4003.user.api.request.UserCreationRequest;
import ca.ulaval.glo4003.user.api.request.UserLoginRequest;
import ca.ulaval.glo4003.user.api.response.UserLoginResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.restassured.RestAssured;
import jakarta.ws.rs.core.HttpHeaders;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static ca.ulaval.glo4003.sulvlo.integration.order.OrderCreateTestIT.createPassOrder;
import static ca.ulaval.glo4003.sulvlo.integration.order.OrderCreateTestIT.getPassCreationRequest;
import static ca.ulaval.glo4003.sulvlo.integration.payment.PaymentTestIT.*;

public class BikeTestIT extends ServerTestIT {
	private static final String USER_ID_HEADER = "USER_ID";
	private UserCreationRequest createdUser;
	private String token;
	private String passOrderNumber;
	private String paymentNumber;

	@BeforeEach
	void givenUserWithPass() throws JsonProcessingException {
		createdUser = UserCreateTestIT.getUserCreationRequest();
		UserCreateTestIT.createUser(createdUser);
		token = UserLoginTestIT.loginUser(new UserLoginRequest(createdUser.getEmail(), createdUser.getPassword()))
				.as(UserLoginResponse.class).getToken();
		createPassOrder(getPassCreationRequest(), createdUser.getiDUL(), token);
		passOrderNumber =
				createPassOrder(getPassCreationRequest(), createdUser.getiDUL(), token).as(NewOrderResponse.class)
						.getOrderNumber();
		paymentNumber =
				createPaymentInfo(createCreditInfoRequest(), createdUser.getiDUL(), token).as(NewPaymentResponse.class)
						.getPaymentNumber();
	}

	@Test
	void givenPayedPass_whenGenerateActivationCode_thenOk() throws JsonProcessingException {
		//given
		payOrder(passOrderNumber, paymentNumber, createdUser.getiDUL(), token);
		//when
		//then
		generateActivationCode(createdUser.getiDUL(), token).then().assertThat().statusCode(204);
	}

	public static io.restassured.response.Response generateActivationCode(String userId, String token) {
		return RestAssured.given()
				.port(IT_TEST_PORT)
				.header(USER_ID_HEADER, userId)
				.header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
				.get("/api/bikes/authorize");
	}

	@Test
	void givenNotPayedPass_whenGenerateActivationCode_thenException() {
		//given
		//when
		ErrorExceptionResponse errorExceptionResponse = generateActivationCode(createdUser.getiDUL(), token)
				.as(ErrorExceptionResponse.class);
		//then
		Assertions.assertEquals("Unable to find any valid pass for this user", errorExceptionResponse.getDescription());
	}

	@Test
	void givenPayedPassAndActivationCode_whenLease_thenOk() throws JsonProcessingException {
		//given
		String validStationName = "Entrée PEPS #3";
		int validPosition = 2;
		payOrder(passOrderNumber, paymentNumber, createdUser.getiDUL(), token);
		generateActivationCode(createdUser.getiDUL(), token);
		String activationToken = sulvloApp.getServiceLocator().dependencyFor(ActivationRepository.class)
				.findWithHolderNumber(createdUser.getiDUL()).tokenNumber();
		//when
		//then
		leaseBike(validStationName, validPosition, activationToken, createdUser.getiDUL(), token)
				.then().statusCode(204);
	}

	public static io.restassured.response.Response leaseBike(String stationName, int bikePosition,
	                                                         String activationToken, String userId, String token) {
		return RestAssured.given()
				.port(IT_TEST_PORT)
				.header(USER_ID_HEADER, userId)
				.header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
				.queryParam("stationName", stationName)
				.queryParam("bikePosition", bikePosition)
				.queryParam("activationCode", activationToken)
				.post("/api/bikes/lease");
	}

	@Test
	void givenLeasedBike_whenReturn_thenOk() throws JsonProcessingException {
		//given
		String validStationName = "Entrée PEPS #3";
		int validPosition = 2;
		payOrder(passOrderNumber, paymentNumber, createdUser.getiDUL(), token);
		generateActivationCode(createdUser.getiDUL(), token);
		String activationToken = sulvloApp.getServiceLocator().dependencyFor(ActivationRepository.class)
				.findWithHolderNumber(createdUser.getiDUL()).tokenNumber();
		leaseBike(validStationName, validPosition, activationToken, createdUser.getiDUL(), token);
		//when
		returnBike(validStationName, validPosition, createdUser.getiDUL(), token).then().statusCode(204);
	}

	public static io.restassured.response.Response returnBike(String stationName, int bikePosition, String userId,
	                                                          String token) {
		return RestAssured.given()
				.port(IT_TEST_PORT)
				.header(USER_ID_HEADER, userId)
				.header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
				.queryParam("stationName", stationName)
				.queryParam("bikePosition", bikePosition)
				.post("/api/bikes/return");
	}

	@Test
	void givenLeasedBikeWithTech_whenReturn_thenOk() throws JsonProcessingException {
		//given
		String validStationName = "Entrée PEPS #3";
		int validPosition = 2;
		String techIdul = "SEBEY";
		String techToken = UserLoginTestIT.loginUser(new UserLoginRequest("tech@tech.com", "pwd"))
				.as(UserLoginResponse.class).getToken();
		generateActivationCode(techIdul, techToken);
		String activationToken = sulvloApp.getServiceLocator().dependencyFor(ActivationRepository.class)
				.findWithHolderNumber(techIdul).tokenNumber();
		leaseBike(validStationName, validPosition, activationToken, "SEBEY", techToken);
		//when
		returnBike(validStationName, validPosition, techIdul, techToken).then().statusCode(204);
	}


}
