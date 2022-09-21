package ca.ulaval.glo4003.integration.health;

import ca.ulaval.glo4003.health.api.response.HealthStatusResponse;
import ca.ulaval.glo4003.integration.ServerTestIT;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

public class HealthTestIT extends ServerTestIT {
	@Test
	void whenCheckHealth_thenStatus200() {
		checkHealth().then().assertThat().statusCode(200);
	}

	@Test
	void whenCheckHealth_thenHealthResponse() {
		HealthStatusResponse[] healthResponse = checkHealth().as(HealthStatusResponse[].class);
		Assertions.assertTrue(Arrays.stream(healthResponse).toList().stream().allMatch(response -> response.getStatus().equals("UP")));
	}

	public static io.restassured.response.Response checkHealth() {
		return RestAssured.given().header("Content-Type", "application/json").port(IT_TEST_PORT).basePath("/api/health/persistence").get();
	}
}
