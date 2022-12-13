package ca.ulaval.glo4003.config.http;

import org.eclipse.jetty.server.Server;
import org.glassfish.jersey.jetty.JettyHttpContainerFactory;
import org.glassfish.jersey.server.ResourceConfig;

import java.net.URI;

public class ServerFactory {
    private static final String LOCAL_HOST = "http://0.0.0.0:%s/";
    private final ResourceConfig resourceConfig;

    public ServerFactory(ResourceConfig resourceConfig) {
        this.resourceConfig = resourceConfig;
    }

    public Server createLocalServer(HttpConfigDto httpConfig) {
        URI uri = URI.create(String.format(LOCAL_HOST, httpConfig.port()));
        //todo sortir la méthode create server et mettre dasn le main
        return JettyHttpContainerFactory.createServer(uri, this.resourceConfig);
    }
}
