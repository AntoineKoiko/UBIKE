package ca.ulaval.glo4003.app.env.provider;

import ca.ulaval.glo4003.app.env.AppConfigDto;
import ca.ulaval.glo4003.app.http.HttpConfigDto;

import java.security.InvalidParameterException;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SystemConfigProvider {
	private static final String PORT_VAR = "PORT";
	private static final Logger LOGGER = Logger.getLogger(SystemConfigProvider.class.getName());

	public AppConfigDto resolveEnvVariables() throws InvalidParameterException {
		HttpConfigDto httpConfigDto = createHttpConfigDto();
		LOGGER.log(Level.INFO, "Sys env. variables resolved - port:{0}",
				new String[]{String.valueOf(httpConfigDto.port())});
		return new AppConfigDto(httpConfigDto);
	}

	private HttpConfigDto createHttpConfigDto() {
		int port = Integer.parseInt(fetchEnvVariable(PORT_VAR));
		return new HttpConfigDto(port);

	}

	private String fetchEnvVariable(String name) {
		return Optional.ofNullable(System.getenv().get(name)).orElseThrow(() -> new InvalidParameterException("Failed to fetch sys env. variable: " + name));
	}
}
