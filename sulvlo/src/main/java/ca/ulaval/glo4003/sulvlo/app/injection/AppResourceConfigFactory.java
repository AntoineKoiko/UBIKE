package ca.ulaval.glo4003.sulvlo.app.injection;

import ca.ulaval.glo4003.jetty_resource_register.domain.RegisteredResourceConfigFactory;
import ca.ulaval.glo4003.jetty_resource_register.domain.ResourceFinder;
import ca.ulaval.glo4003.locator.domain.InjectionServiceLocator;
import ca.ulaval.glo4003.sulvlo.auth.http.AuthRequestFilter;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.ServerProperties;

public class AppResourceConfigFactory extends RegisteredResourceConfigFactory {
    @Override
    public ResourceConfig createResourceConfig(InjectionServiceLocator injectionServiceLocator, ResourceFinder resourceFinder) {
        ResourceConfig resourceConfig = super.createResourceConfig(injectionServiceLocator, resourceFinder);
        resourceConfig.register(AuthRequestFilter.class);
        resourceConfig.property(ServerProperties.BV_SEND_ERROR_IN_RESPONSE, true);
        return resourceConfig;
    }
}
