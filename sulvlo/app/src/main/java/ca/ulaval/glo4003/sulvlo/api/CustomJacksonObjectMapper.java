package ca.ulaval.glo4003.sulvlo.api;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.passe.api.request.PassCreationRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

@Component(uniqueName = "customJacksonObjectMapper")
public class CustomJacksonObjectMapper extends ObjectMapper {
	public CustomJacksonObjectMapper() {
		this.enable(SerializationFeature.INDENT_OUTPUT);
		this.registerSubtypes(PassCreationRequest.class);
	}
}
