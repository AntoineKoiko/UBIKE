package ca.ulaval.glo4003.integration.health;

import ca.ulaval.glo4003.health.api.response.HealthStatusDto;
import ca.ulaval.glo4003.integration.ServerTestIT;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

public class HealthTestIT extends ServerTestIT {
	@Test
	void whenCheckHealth_thenStatus200() {
		checkHealth().then().assertThat().statusCode(200);
	}

	@Test
	void whenCheckHealth_thenHealthResponse() {
		HealthStatusDto[] healthResponse = checkHealth().as(HealthStatusDto[].class);
	}

	public static io.restassured.response.Response checkHealth() {
		return RestAssured.given().header("Content-Type", "application/json").port(PORT).basePath("/api/health/persistence").get();
	}
}
