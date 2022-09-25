package ca.ulaval.glo4003.sulvlo;


import ca.ulaval.glo4003.auth.http.AuthResourceConfig;
import ca.ulaval.glo4003.config.env.AppConfig;
import ca.ulaval.glo4003.config.env.AppConfigService;
import ca.ulaval.glo4003.config.env.provider.DefaultConfigProvider;
import ca.ulaval.glo4003.config.env.provider.SystemConfigProvider;
import ca.ulaval.glo4003.config.http.AppResourceConfig;
import ca.ulaval.glo4003.config.http.ServerFactory;
import ca.ulaval.glo4003.exception.api.ErrorExceptionAssembler;
import ca.ulaval.glo4003.exception.api.ErrorExceptionMapper;
import ca.ulaval.glo4003.exception.http.ExceptionResourceConfig;
import ca.ulaval.glo4003.injection.algo.CallBackChecker;
import ca.ulaval.glo4003.injection.algo.DependencySorterImpl;
import ca.ulaval.glo4003.injection.domain.InjectionServiceLocator;
import ca.ulaval.glo4003.injection.domain.finder.ComponentConstructorFinderStrategy;
import ca.ulaval.glo4003.injection.domain.finder.ComponentInjectionFactoryFinderStrategy;
import ca.ulaval.glo4003.injection.service.InjectionServiceLocatorFactory;
import ca.ulaval.glo4003.sulvlo.api.ErrorExceptionMapperServiceComposite;
import ca.ulaval.glo4003.user.http.UserResourceConfig;
import org.eclipse.jetty.server.Server;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;

public class SulvloApp implements Runnable {
	private static final Logger LOGGER = LoggerFactory.getLogger(SulvloApp.class);
	private static final String ROOT_PKG_NAME = "ca.ulaval.glo4003";
	private final AppConfig appConfig;
	private boolean joinThreads = true;
	private Server server;

	public SulvloApp(AppConfig appConfig) {
		this.appConfig = appConfig;
	}

	public static void main(String[] args) {
		AppConfigService appConfigService =
				new AppConfigService(new SystemConfigProvider(), new DefaultConfigProvider());
		new SulvloApp(appConfigService.createAppConfig()).run();
	}

	@Override
	public void run() {
		try {
			InjectionServiceLocator serviceLocator =
					new InjectionServiceLocatorFactory(Arrays.asList(new ComponentConstructorFinderStrategy(),
							new ComponentInjectionFactoryFinderStrategy())).extractInjectionContext(
							ROOT_PKG_NAME, new DependencySorterImpl(new CallBackChecker()));
			serviceLocator.loadDependencies();
			AppResourceConfig resourceConfig = new AppResourceConfig(
					new AuthResourceConfig(new ExceptionResourceConfig(new UserResourceConfig(serviceLocator),
							new ErrorExceptionMapper(new ErrorExceptionAssembler(),
									serviceLocator.dependencyFor(ErrorExceptionMapperServiceComposite.class))),
							serviceLocator));
			server = new ServerFactory(resourceConfig).createLocalServer(appConfig.httpConfig());
			shutdownHook(server);
			if (joinThreads) {
				Thread.currentThread().join();
			}
		} catch (InterruptedException e) {
			LOGGER.error("Error starting up the server", e);
		} catch (RuntimeException e) {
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
