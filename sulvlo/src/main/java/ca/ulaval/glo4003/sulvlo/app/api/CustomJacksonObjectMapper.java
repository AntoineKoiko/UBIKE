package ca.ulaval.glo4003.sulvlo.app.api;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

@Component(uniqueName = "customJacksonObjectMapper")
public class CustomJacksonObjectMapper extends ObjectMapper {
	public CustomJacksonObjectMapper() {
		this.findAndRegisterModules();
		this.enable(SerializationFeature.INDENT_OUTPUT);
		this.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		this.configure(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES, false);
	}
}
