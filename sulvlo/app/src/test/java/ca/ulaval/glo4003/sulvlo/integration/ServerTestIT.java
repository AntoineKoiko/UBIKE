package ca.ulaval.glo4003.sulvlo.integration;

import ca.ulaval.glo4003.config.env.AppConfig;
import ca.ulaval.glo4003.config.http.HttpConfigDto;
import ca.ulaval.glo4003.sulvlo.SulvloApp;
import org.eclipse.jetty.server.Server;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public abstract class ServerTestIT {
	protected static final int IT_TEST_PORT = 8181;
	private Server server;

	@BeforeEach
	void startServer() {
		SulvloApp sulvloApp = new SulvloApp(getAppConfig());
		sulvloApp.setJoinThreads(false);
		sulvloApp.run();
		this.server = sulvloApp.getServer();
	}

	private AppConfig getAppConfig() {
		return new AppConfig(new HttpConfigDto(IT_TEST_PORT));
	}

	@AfterEach
	void stopServer() throws Exception {
		this.server.stop();
	}
}
