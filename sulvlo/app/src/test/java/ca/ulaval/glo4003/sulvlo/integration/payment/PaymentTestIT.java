package ca.ulaval.glo4003.sulvlo.integration.payment;

import ca.ulaval.glo4003.order.api.response.NewOrderResponse;
import ca.ulaval.glo4003.payment.api.request.CreditInfoCreationRequest;
import ca.ulaval.glo4003.payment.api.request.OrderPaymentRequest;
import ca.ulaval.glo4003.payment.api.response.NewPaymentResponse;
import ca.ulaval.glo4003.sulvlo.integration.ServerTestIT;
import ca.ulaval.glo4003.sulvlo.integration.user.UserCreateTestIT;
import ca.ulaval.glo4003.sulvlo.integration.user.UserLoginTestIT;
import ca.ulaval.glo4003.user.api.request.UserCreationRequest;
import ca.ulaval.glo4003.user.api.request.UserLoginRequest;
import ca.ulaval.glo4003.user.api.response.UserLoginResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import jakarta.ws.rs.core.HttpHeaders;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static ca.ulaval.glo4003.sulvlo.integration.order.OrderCreateTestIT.createPassOrder;
import static ca.ulaval.glo4003.sulvlo.integration.order.OrderCreateTestIT.getPassCreationRequest;

public class PaymentTestIT extends ServerTestIT {
	private static final String USER_ID_HEADER = "USER_ID";
	private UserCreationRequest createdUser;
	private String token;

	@BeforeEach
	void setup() throws JsonProcessingException {
		createdUser = UserCreateTestIT.getUserCreationRequest();
		UserCreateTestIT.createUser(createdUser);
		token = UserLoginTestIT.loginUser(new UserLoginRequest(createdUser.getEmail(), createdUser.getPassword()))
				.as(UserLoginResponse.class).getToken();
	}

	@Test
	void givenOrderAndPaymentInfo_whenPay_thenOrderIsPayed() throws JsonProcessingException {
		//given
		String orderNumber =
				createPassOrder(getPassCreationRequest(), createdUser.getiDUL(), token).as(NewOrderResponse.class)
						.getOrderNumber();
		String paymentNumber =
				createPaymentInfo(createCreditInfoRequest(), createdUser.getiDUL(), token).as(NewPaymentResponse.class)
						.getPaymentNumber();
		//when
		//then
		payOrder(orderNumber, paymentNumber, createdUser.getiDUL(), token).then().statusCode(204);
	}

	public static io.restassured.response.Response createPaymentInfo(
			CreditInfoCreationRequest creditInfoCreationRequest,
			String userId, String token)
			throws JsonProcessingException {
		return RestAssured.given()
				.header("Content-Type", "application/json")
				.header(USER_ID_HEADER, userId)
				.header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
				.port(IT_TEST_PORT)
				.body(new ObjectMapper().writeValueAsString(creditInfoCreationRequest)).post("/api/payment/create");
	}

	public static CreditInfoCreationRequest createCreditInfoRequest() {
		CreditInfoCreationRequest creditInfoCreationRequest = new CreditInfoCreationRequest();
		creditInfoCreationRequest.setCardCvc("533");
		creditInfoCreationRequest.setCardExpiration("05/99");
		creditInfoCreationRequest.setCardNumber("5298378387999261");
		return creditInfoCreationRequest;
	}

	public static Response payOrder(String orderNumber, String paymentNumber, String userId, String token)
			throws JsonProcessingException {
		OrderPaymentRequest orderPaymentRequest = new OrderPaymentRequest();
		orderPaymentRequest.setOrderNumber(orderNumber);
		orderPaymentRequest.setPaymentInfoNumber(paymentNumber);
		return RestAssured.given()
				.header("Content-Type", "application/json")
				.header(USER_ID_HEADER, userId)
				.header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
				.port(IT_TEST_PORT)
				.body(new ObjectMapper().writeValueAsString(orderPaymentRequest)).post("/api/payment/pay");
	}
}
