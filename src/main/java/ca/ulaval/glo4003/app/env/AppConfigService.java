package ca.ulaval.glo4003.app.env;

import ca.ulaval.glo4003.app.env.provider.DefaultConfigProvider;
import ca.ulaval.glo4003.app.env.provider.SystemConfigProvider;

import java.security.InvalidParameterException;
import java.util.Optional;
import java.util.function.Supplier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AppConfigService {
	private final SystemConfigProvider systemConfigProvider;
	private final DefaultConfigProvider defaultConfigProvider;
	private static final Logger LOGGER = LoggerFactory.getLogger(AppConfigService.class);

	public AppConfigService(SystemConfigProvider systemConfigProvider, DefaultConfigProvider defaultConfigProvider) {
		this.systemConfigProvider = systemConfigProvider;
		this.defaultConfigProvider = defaultConfigProvider;
	}

	public AppConfig createAppConfig() {
		Supplier<AppConfig> supplierArgConfig = systemConfigProvider::resolveEnvVariables;
		AppConfig computedConfigDto = tryCreateConfig(supplierArgConfig);
		return Optional.ofNullable(computedConfigDto).orElseGet(defaultConfigProvider::resolveEnvVariables);
	}

	private AppConfig tryCreateConfig(Supplier<AppConfig> supplier) {
		try {
			return supplier.get();
		} catch (InvalidParameterException invalidParameterException) {
			LOGGER.warn(invalidParameterException.getMessage());
			return null;
		}
	}
}
