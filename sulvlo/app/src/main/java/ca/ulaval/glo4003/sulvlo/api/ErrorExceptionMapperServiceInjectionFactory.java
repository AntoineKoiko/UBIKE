package ca.ulaval.glo4003.sulvlo.api;

import ca.ulaval.glo4003.exception.service.ErrorExceptionMapperService;
import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.injection.domain.annotation.InjectionFactory;

import java.util.List;

@InjectionFactory
public class ErrorExceptionMapperServiceInjectionFactory {
	@Component(uniqueName = "errorExceptionMapperServiceComposite")
	public ErrorExceptionMapperServiceComposite createErrorExceptionMapperServiceComposite(
			@Autowired(uniqueName = "appErrorExceptionMapperService") ErrorExceptionMapperService errorExceptionMapperService) {
		return new ErrorExceptionMapperServiceComposite(List.of(errorExceptionMapperService));
	}
}
