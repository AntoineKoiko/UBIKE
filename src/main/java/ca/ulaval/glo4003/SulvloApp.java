package ca.ulaval.glo4003;

import ca.ulaval.glo4003.app.env.AppConfigDto;
import ca.ulaval.glo4003.app.env.AppConfigFactory;
import ca.ulaval.glo4003.app.env.provider.DefaultConfigProvider;
import ca.ulaval.glo4003.app.env.provider.SystemConfigProvider;
import ca.ulaval.glo4003.app.http.HttpServerConfig;
import ca.ulaval.glo4003.app.http.HttpServerFactory;
import org.eclipse.jetty.server.Server;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SulvloApp implements Runnable {
	private static final Logger LOGGER = LoggerFactory.getLogger(SulvloApp.class);
	private final AppConfigDto appConfig;

	private boolean joinThreads = true;

	private Server server;

	public SulvloApp(AppConfigDto appConfig) {
		this.appConfig = appConfig;
	}

	public static void main(String[] args) {
		AppConfigFactory appConfigFactory = new AppConfigFactory(new SystemConfigProvider(), new DefaultConfigProvider());
		new SulvloApp(appConfigFactory.createAppConfig()).run();
	}

	@Override
	public void run() {
		try {
			server = new HttpServerFactory(new HttpServerConfig()).createLocalServer(appConfig.httpConfig());
			shutdownHook(server);
			if (joinThreads) {
				Thread.currentThread().join();
			}
		} catch (InterruptedException e) {
			LOGGER.error("Error starting up the server", e);
		}
	}

	private static void shutdownHook(Server server) {
		Runtime.getRuntime().addShutdownHook(new Thread(() -> {
			try {
				server.stop();
				LOGGER.info("Done, exit.");
			} catch (Exception e) {
				LOGGER.error("Error shutting down the server", e);
			}
		}));
	}

	public void setJoinThreads(boolean joinThreads) {
		this.joinThreads = joinThreads;
	}

	public Server getServer() {
		return server;
	}
}
