package ca.ulaval.glo4003.jetty_resource_register.domain;

import ca.ulaval.glo4003.locator.domain.InjectionServiceLocator;
import org.glassfish.jersey.server.ResourceConfig;

import java.util.List;

public class RegisteredResourceConfigFactory {
    public ResourceConfig createResourceConfig(InjectionServiceLocator injectionServiceLocator,
                                               ResourceFinder resourceFinder) {
        List<Object> resources = resourceFinder.findResources(injectionServiceLocator).stream()
                .map(injectionServiceLocator::dependencyFor)
                .toList();
        return new AppResourceConfig(resources);
    }
}
