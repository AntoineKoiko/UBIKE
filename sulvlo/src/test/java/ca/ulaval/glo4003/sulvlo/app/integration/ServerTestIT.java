package ca.ulaval.glo4003.sulvlo.app.integration;

import ca.ulaval.glo4003.config.env.AppConfig;
import ca.ulaval.glo4003.config.http.HttpConfigDto;
import ca.ulaval.glo4003.sulvlo.app.SulvloApp;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public abstract class ServerTestIT {
    public static final int IT_TEST_PORT = 8181;
    private static final String LOCAL_HOST = "http://0.0.0.0:%s/";
    protected SulvloApp sulvloApp;

    @BeforeEach
    void startServer() {
        sulvloApp = new SulvloApp(getAppConfig());
        sulvloApp.setJoinThreads(false);
        sulvloApp.run();
    }

    private AppConfig getAppConfig() {
        return new AppConfig(new HttpConfigDto(IT_TEST_PORT, LOCAL_HOST));
    }

    @AfterEach
    void stopServer() throws Exception {
        this.sulvloApp.stop();
    }
}
