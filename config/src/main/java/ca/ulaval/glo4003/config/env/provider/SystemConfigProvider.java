package ca.ulaval.glo4003.config.env.provider;

import ca.ulaval.glo4003.config.env.AppConfig;
import ca.ulaval.glo4003.config.http.HttpConfigDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.security.InvalidParameterException;
import java.util.Optional;

public class SystemConfigProvider {
	private static final String PORT_VAR = "PORT";
	private static final Logger LOGGER = LoggerFactory.getLogger(SystemConfigProvider.class);

	public AppConfig resolveEnvVariables() throws InvalidParameterException {
		HttpConfigDto httpConfigDto = createHttpConfigDto();
		LOGGER.info("Sys env. variables resolved - port:{}", httpConfigDto.port());
		return new AppConfig(httpConfigDto);
	}

	private HttpConfigDto createHttpConfigDto() {
		int port = Integer.parseInt(fetchEnvVariable(PORT_VAR));
		return new HttpConfigDto(port);

	}

	private String fetchEnvVariable(String name) {
		return Optional.ofNullable(System.getenv().get(name))
				.orElseThrow(() -> new InvalidParameterException("Failed to fetch sys env. variable: " + name));
	}
}
