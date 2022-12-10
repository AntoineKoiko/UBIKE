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
			@Autowired(uniqueName = "appErrorExceptionMapperService") ErrorExceptionMapperService errorExceptionMapperService) {
		return new ErrorExceptionMapperServiceComposite(List.of(errorExceptionMapperService));
	}


	@Register
	@Component(uniqueName = "errorExceptionMapperResource")
	public ErrorExceptionMapperResource createErrorExceptionMapperResource(
			@Autowired(uniqueName = "errorExceptionMapperServiceComposite") ErrorExceptionMapperService errorExceptionMapperService,
			@Autowired(uniqueName = "errorExceptionAssembler") ErrorExceptionAssembler errorExceptionAssembler) {
		return new ErrorExceptionMapperResource(errorExceptionAssembler, errorExceptionMapperService);
	}
}
