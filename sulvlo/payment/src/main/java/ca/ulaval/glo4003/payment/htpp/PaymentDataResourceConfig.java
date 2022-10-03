package ca.ulaval.glo4003.payment.htpp;

import ca.ulaval.glo4003.injection.domain.InjectionServiceLocator;
import ca.ulaval.glo4003.payment.api.PaymentDataRessource;
import org.glassfish.jersey.server.ResourceConfig;

public class PaymentDataResourceConfig extends ResourceConfig {

    public PaymentDataResourceConfig(ResourceConfig original, InjectionServiceLocator serviceLocator) {
        super(original);
        registerContext(serviceLocator);
    }

    private void registerContext(InjectionServiceLocator serviceLocator) {
        register(serviceLocator.dependencyFor(PaymentDataRessource.class));
        this.getResources();
    }

    public PaymentDataResourceConfig(InjectionServiceLocator serviceLocator) {
        registerContext(serviceLocator);
    }
}
