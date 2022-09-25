package ca.ulaval.glo4003.config.env.provider;

import ca.ulaval.glo4003.config.env.AppConfig;
import ca.ulaval.glo4003.config.http.HttpConfigDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.security.InvalidParameterException;

public class DefaultConfigProvider {

	private static final int DEFAULT_PORT = 8080;
	private static final Logger LOGGER = LoggerFactory.getLogger(DefaultConfigProvider.class);

	public AppConfig resolveEnvVariables() throws InvalidParameterException {
		HttpConfigDto httpConfigDto = new HttpConfigDto(DEFAULT_PORT);
		LOGGER.info("Default config resolved - port:{}", httpConfigDto.port());
		return new AppConfig(httpConfigDto);
	}
}
