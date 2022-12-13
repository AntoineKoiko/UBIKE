package ca.ulaval.glo4003.sulvlo.app;


import ca.ulaval.glo4003.config.env.AppConfig;
import ca.ulaval.glo4003.config.env.AppConfigService;
import ca.ulaval.glo4003.config.env.provider.DefaultConfigProvider;
import ca.ulaval.glo4003.jetty_resource_register.domain.ResourceFinder;
import ca.ulaval.glo4003.locator.domain.InjectionServiceLocator;
import ca.ulaval.glo4003.sulvlo.app.injection.AppInjectionServiceLocatorFactory;
import ca.ulaval.glo4003.sulvlo.app.injection.AppResourceConfigFactory;
import org.eclipse.jetty.server.Server;
import org.glassfish.jersey.jetty.JettyHttpContainerFactory;
import org.glassfish.jersey.server.ResourceConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SulvloApp implements Runnable {
    private static final Logger LOGGER = LoggerFactory.getLogger(SulvloApp.class);

    private final AppConfig appConfig;
    private boolean joinThreads = true;
    private Server server;
    private InjectionServiceLocator serviceLocator;

    public SulvloApp(AppConfig appConfig) {
        this.appConfig = appConfig;
    }

    public static void main(String[] args) {
        AppConfigService appConfigService =
                new AppConfigService(new DefaultConfigProvider());
        new SulvloApp(appConfigService.createAppConfig()).run();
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

    @Override
    public void run() {
        try {
            serviceLocator = new AppInjectionServiceLocatorFactory().createServiceLocator();
            serviceLocator.loadDependencies();
            ResourceConfig resourceConfig =
                    new AppResourceConfigFactory().createResourceConfig(serviceLocator, new ResourceFinder());
            resourceConfig.getResources();
            server = JettyHttpContainerFactory.createServer(appConfig.httpConfig().createUri(), resourceConfig);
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

    public void setJoinThreads(boolean joinThreads) {
        this.joinThreads = joinThreads;
    }

    public InjectionServiceLocator getServiceLocator() {
        return serviceLocator;
    }

    public void stop() throws Exception {
        this.server.stop();
    }
}
