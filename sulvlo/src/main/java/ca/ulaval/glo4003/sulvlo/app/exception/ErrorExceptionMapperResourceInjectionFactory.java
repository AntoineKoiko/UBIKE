package ca.ulaval.glo4003.sulvlo.app.exception;

import ca.ulaval.glo4003.exception.api.ErrorExceptionAssembler;
import ca.ulaval.glo4003.exception.api.ErrorExceptionMapperResource;
import ca.ulaval.glo4003.exception.service.ErrorExceptionMapperService;
import ca.ulaval.glo4003.jetty_resource_register.domain.Register;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;

import java.util.List;

@InjectionFactory
public class ErrorExceptionMapperResourceInjectionFactory {
    @Component(uniqueName = "errorExceptionAssembler")
    public ErrorExceptionAssembler createErrorExceptionAssembler() {
        return new ErrorExceptionAssembler();
    }

    @Component(uniqueName = "errorExceptionMapperServiceComposite")
    public ErrorExceptionMapperServiceComposite createErrorExceptionMapperServiceComposite(
            @Autowired(uniqueName = "apiMappingErrorExceptionMapper") ErrorExceptionMapperService apiMappingErrorExceptionMapper,
            @Autowired(uniqueName = "accountExceptionMapper") ErrorExceptionMapperService accountExceptionMapper,
            @Autowired(uniqueName = "bikeExceptionMapper") ErrorExceptionMapperService bikeExceptionMapper,
            @Autowired(uniqueName = "paymentExceptionMapper") ErrorExceptionMapperService paymentExceptionMapper,
            @Autowired(uniqueName = "stationExceptionMapper") ErrorExceptionMapperService stationExceptionMapper,
            @Autowired(uniqueName = "tripExceptionMapper") ErrorExceptionMapperService tripExceptionMapper,
            @Autowired(uniqueName = "userExceptionMapper") ErrorExceptionMapperService userExceptionMapper) {
        return new ErrorExceptionMapperServiceComposite(
                List.of(
                        apiMappingErrorExceptionMapper,
                        accountExceptionMapper,
                        bikeExceptionMapper,
                        paymentExceptionMapper,
                        stationExceptionMapper,
                        tripExceptionMapper,
                        userExceptionMapper)
        );
    }


    @Register
    @Component(uniqueName = "errorExceptionMapperResource")
    public ErrorExceptionMapperResource createErrorExceptionMapperResource(
            @Autowired(uniqueName = "errorExceptionMapperServiceComposite") ErrorExceptionMapperService errorExceptionMapperService,
            @Autowired(uniqueName = "errorExceptionAssembler") ErrorExceptionAssembler errorExceptionAssembler) {
        return new ErrorExceptionMapperResource(errorExceptionAssembler, errorExceptionMapperService);
    }
}
