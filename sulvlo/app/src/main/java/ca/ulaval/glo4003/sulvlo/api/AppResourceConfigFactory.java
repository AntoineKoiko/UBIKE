package ca.ulaval.glo4003.sulvlo.api;

import ca.ulaval.glo4003.auth.http.AuthResourceConfig;
import ca.ulaval.glo4003.exception.api.ErrorExceptionAssembler;
import ca.ulaval.glo4003.exception.api.ErrorExceptionMapper;
import ca.ulaval.glo4003.exception.http.ExceptionResourceConfig;
import ca.ulaval.glo4003.injection.domain.InjectionServiceLocator;
import ca.ulaval.glo4003.order.http.OrderResourceConfig;
import ca.ulaval.glo4003.passe.http.PasseResourceConfig;
import ca.ulaval.glo4003.user.http.UserResourceConfig;
import org.glassfish.jersey.server.ResourceConfig;

public class AppResourceConfigFactory {
    private final InjectionServiceLocator serviceLocator;

    public AppResourceConfigFactory(InjectionServiceLocator serviceLocator) {
        this.serviceLocator = serviceLocator;
    }

    public ResourceConfig createResourceConfig() {
        UserResourceConfig userResourceConfig = new UserResourceConfig(serviceLocator);
        OrderResourceConfig orderResourceConfig = new OrderResourceConfig(userResourceConfig, serviceLocator);
        PasseResourceConfig passeResourceConfig = new PasseResourceConfig(orderResourceConfig, serviceLocator);

        ExceptionResourceConfig exceptionResourceConfig = getExceptionResourceConfig(passeResourceConfig);
        return new AuthResourceConfig(exceptionResourceConfig,
                serviceLocator);
    }

    private ExceptionResourceConfig getExceptionResourceConfig(ResourceConfig userResourceConfig) {
        ErrorExceptionMapperServiceComposite mapperServiceComposite =
                serviceLocator.dependencyFor(ErrorExceptionMapperServiceComposite.class);
        ErrorExceptionAssembler errorExceptionAssembler = new ErrorExceptionAssembler();
        ErrorExceptionMapper errorExceptionMapper = new ErrorExceptionMapper(errorExceptionAssembler,
                mapperServiceComposite);
        return new ExceptionResourceConfig(userResourceConfig,
                errorExceptionMapper);
    }
}
