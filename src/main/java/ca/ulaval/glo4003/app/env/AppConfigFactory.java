package ca.ulaval.glo4003.app.env;

import ca.ulaval.glo4003.app.env.provider.DefaultConfigProvider;
import ca.ulaval.glo4003.app.env.provider.SystemConfigProvider;

import java.security.InvalidParameterException;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AppConfigFactory {
	private final SystemConfigProvider systemConfigProvider;
	private final DefaultConfigProvider defaultConfigProvider;
	private static final Logger LOGGER = Logger.getLogger(AppConfigFactory.class.getName());

	public AppConfigFactory(SystemConfigProvider systemConfigProvider, DefaultConfigProvider defaultConfigProvider) {
		this.systemConfigProvider = systemConfigProvider;
		this.defaultConfigProvider = defaultConfigProvider;
	}

	public AppConfigDto createAppConfig() {
		Supplier<AppConfigDto> supplierArgConfig = systemConfigProvider::resolveEnvVariables;
		AppConfigDto computedConfigDto = tryCreateConfig(supplierArgConfig);
		return Optional.ofNullable(computedConfigDto).orElseGet(defaultConfigProvider::resolveEnvVariables);
	}

	private AppConfigDto tryCreateConfig(Supplier<AppConfigDto> supplier) {
		try {
			return supplier.get();
		} catch (InvalidParameterException invalidParameterException) {
			LOGGER.log(Level.WARNING, invalidParameterException.getMessage());
			return null;
		}
	}
}
