package ca.ulaval.glo4003.config.env;

import ca.ulaval.glo4003.config.env.provider.DefaultConfigProvider;


public class AppConfigService {
    private final DefaultConfigProvider defaultConfigProvider;

    public AppConfigService(DefaultConfigProvider defaultConfigProvider) {
        this.defaultConfigProvider = defaultConfigProvider;
    }

    public AppConfig createAppConfig() {
        return defaultConfigProvider.resolveEnvVariables();
    }
}
