package ca.ulaval.glo4003;

import ca.ulaval.glo4003.app.dependency.injection.AppContextFactory;
import ca.ulaval.glo4003.app.dependency.injection.AssemblerFactory;
import ca.ulaval.glo4003.app.dependency.injection.RepositoryFactory;
import ca.ulaval.glo4003.app.dependency.injection.ServiceFactory;
import ca.ulaval.glo4003.app.env.AppConfig;
import ca.ulaval.glo4003.app.env.AppConfigService;
import ca.ulaval.glo4003.app.env.provider.DefaultConfigProvider;
import ca.ulaval.glo4003.app.env.provider.SystemConfigProvider;
import ca.ulaval.glo4003.app.http.AppResourceConfig;
import ca.ulaval.glo4003.app.http.ServerFactory;
import ca.ulaval.glo4003.auth.http.AuthResourceConfig;
import ca.ulaval.glo4003.common.domain.AppContext;
import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import ca.ulaval.glo4003.exception.http.ExceptionResourceConfig;
import ca.ulaval.glo4003.health.http.HealthResourceConfig;
import ca.ulaval.glo4003.user.http.UserResourceConfig;
import org.eclipse.jetty.server.Server;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SulvloApp implements Runnable {
	private static final Logger LOGGER = LoggerFactory.getLogger(SulvloApp.class);
	private final AppConfig appConfig;

	private boolean joinThreads = true;

	private Server server;

	public SulvloApp(AppConfig appConfig) {
		this.appConfig = appConfig;
	}

	public static void main(String[] args) {
		AppConfigService appConfigService = new AppConfigService(new SystemConfigProvider(), new DefaultConfigProvider());
		new SulvloApp(appConfigService.createAppConfig()).run();
	}

	@Override
	public void run() {
		try {
			AppContext appContext = new AppContextFactory(new RepositoryFactory(), new ServiceFactory(), new AssemblerFactory()).createAppContext();
			AppResourceConfig resourceConfig = new AppResourceConfig(
					new AuthResourceConfig(
							new ExceptionResourceConfig(
									new UserResourceConfig(
											new HealthResourceConfig(appContext),
											appContext),
									appContext),
							appContext),
					appContext);
			server = new ServerFactory(resourceConfig).createLocalServer(appConfig.httpConfig());
			shutdownHook(server);
			if (joinThreads) {
				Thread.currentThread().join();
			}
		} catch (InterruptedException e) {
			LOGGER.error("Error starting up the server", e);
		} catch (AppContextErrorException e) {
			LOGGER.error("Error injecting dependencies", e);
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
