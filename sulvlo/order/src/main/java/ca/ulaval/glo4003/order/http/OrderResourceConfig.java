package ca.ulaval.glo4003.order.http;

import ca.ulaval.glo4003.injection.domain.InjectionServiceLocator;
import ca.ulaval.glo4003.order.api.OrderRessource;
import org.glassfish.jersey.server.ResourceConfig;

public class OrderResourceConfig extends ResourceConfig {


    public OrderResourceConfig(ResourceConfig original, InjectionServiceLocator serviceLocator) {
        super(original);
        registerContext(serviceLocator);
    }

    private void registerContext(InjectionServiceLocator serviceLocator) {
        register(serviceLocator.dependencyFor(OrderRessource.class));
        this.getResources();
    }

    public OrderResourceConfig(InjectionServiceLocator serviceLocator) { registerContext(serviceLocator); }
}
