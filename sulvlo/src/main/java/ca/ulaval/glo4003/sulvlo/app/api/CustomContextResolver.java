package ca.ulaval.glo4003.sulvlo.app.api;

import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.ws.rs.ext.ContextResolver;

@Component(uniqueName = "customJacksonMapper")
@Register
public class CustomContextResolver implements ContextResolver<ObjectMapper> {

	private final ObjectMapper mapper;

	public CustomContextResolver(@Autowired(uniqueName = "customJacksonObjectMapper") ObjectMapper objectMapper) {
		mapper = objectMapper;
	}

	@Override
	public ObjectMapper getContext(Class<?> type) {
		return mapper;
	}

}