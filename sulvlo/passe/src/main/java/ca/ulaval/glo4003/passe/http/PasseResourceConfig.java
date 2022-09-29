package ca.ulaval.glo4003.passe.http;


import ca.ulaval.glo4003.injection.domain.InjectionServiceLocator;
import ca.ulaval.glo4003.passe.api.PasseRessource;
import org.glassfish.jersey.server.ResourceConfig;

public class PasseResourceConfig extends ResourceConfig {


    public PasseResourceConfig(ResourceConfig original, InjectionServiceLocator serviceLocator) {
        super(original);
        registerContext(serviceLocator);
    }

    public PasseResourceConfig(InjectionServiceLocator serviceLocator) {
        registerContext(serviceLocator);
    }

    private void registerContext(InjectionServiceLocator serviceLocator) {
        register(serviceLocator.dependencyFor(PasseRessource.class));
        this.getResources();
    }
}
