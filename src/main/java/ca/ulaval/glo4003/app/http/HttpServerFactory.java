package ca.ulaval.glo4003.app.http;

import org.eclipse.jetty.server.Server;
import org.glassfish.jersey.jetty.JettyHttpContainerFactory;
import org.glassfish.jersey.server.ResourceConfig;

import java.net.URI;

public class HttpServerFactory {
	private final ResourceConfig resourceConfig;
	private static final String LOCAL_HOST = "http://0.0.0.0:%s/";

	public HttpServerFactory(ResourceConfig resourceConfig) {
		this.resourceConfig = resourceConfig;
	}

	public Server createLocalServer(HttpConfigDto httpConfig) {
		URI uri = URI.create(String.format(LOCAL_HOST, httpConfig.port()));
		return JettyHttpContainerFactory.createServer(uri, this.resourceConfig);
	}
}
