package ca.ulaval.glo4003.sulvlo.integration.auth;

import ca.ulaval.glo4003.sulvlo.integration.ServerTestIT;
import ca.ulaval.glo4003.sulvlo.integration.bike.BikeAutorisationTestIT;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class AuthTestIT extends ServerTestIT {

	@Test
	@Disabled
	void whenGenerateActivationCode_whenNotLoggedIn() throws JsonProcessingException {
		BikeAutorisationTestIT.generateActivationCode().then().assertThat().statusCode(403);
	}
}
