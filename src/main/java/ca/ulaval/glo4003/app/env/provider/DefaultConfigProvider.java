package ca.ulaval.glo4003.app.env.provider;

import ca.ulaval.glo4003.app.env.AppConfigDto;
import ca.ulaval.glo4003.app.http.HttpConfigDto;

import java.security.InvalidParameterException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DefaultConfigProvider {

	private static final int DEFAULT_PORT = 8080;
	private static final Logger LOGGER = Logger.getLogger(DefaultConfigProvider.class.getName());

	public AppConfigDto resolveEnvVariables() throws InvalidParameterException {
		HttpConfigDto httpConfigDto = new HttpConfigDto(DEFAULT_PORT);
		LOGGER.log(Level.INFO, "Default config resolved - port:{0}",
				new String[]{String.valueOf(httpConfigDto.port())});
		return new AppConfigDto(httpConfigDto);
	}
}
