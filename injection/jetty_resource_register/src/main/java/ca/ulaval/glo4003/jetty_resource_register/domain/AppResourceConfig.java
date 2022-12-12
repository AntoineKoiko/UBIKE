package ca.ulaval.glo4003.jetty_resource_register.domain;

import org.glassfish.jersey.server.ResourceConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class AppResourceConfig extends ResourceConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger(AppResourceConfig.class);

    public AppResourceConfig(List<Object> objects) {
        objects.forEach(object -> {
            this.register(object);
            LOGGER.info("JETTY - registed resource for {}", object.getClass());
        });
        this.getResources();
    }
}
