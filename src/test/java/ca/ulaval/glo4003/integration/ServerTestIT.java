package ca.ulaval.glo4003.integration;

import ca.ulaval.glo4003.SulvloApp;
import ca.ulaval.glo4003.app.env.AppConfigDto;
import ca.ulaval.glo4003.app.http.HttpConfigDto;
import org.eclipse.jetty.server.Server;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public abstract class ServerTestIT {
	private Server server;
	protected static final int PORT = 8181;

	@BeforeEach
	void startServer() {
		SulvloApp sulvloApp = new SulvloApp(getAppConfig());
		sulvloApp.setJoinThreads(false);
		sulvloApp.run();
		this.server = sulvloApp.getServer();
	}

	private AppConfigDto getAppConfig() {
		return new AppConfigDto(new HttpConfigDto(PORT));
	}

	@AfterEach
	void stopServer() throws Exception {
		this.server.stop();
	}
}
