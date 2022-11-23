package ca.ulaval.glo4003.sulvlo.user;


import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.domain.UserFactory;
import ca.ulaval.glo4003.user.service.dto.UserCreationDto;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

@InjectionFactory
public class UserRepositoryInjectionFactory {
	@Component(uniqueName = "users")
	public Map<Idul, User> createUserData(@Autowired(uniqueName = "userFactory") UserFactory userFactory,
	                                      @Autowired(uniqueName = "customJacksonObjectMapper") ObjectMapper mapper) {
		try (InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream("users.json")) {
			UserCreationDto[] stationDto = mapper.readValue(in, UserCreationDto[].class);
			return Arrays.stream(stationDto).map(userFactory::createUser)
					.collect(Collectors.toMap(user -> user.identification().getIDUL(), user -> user));
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
}
