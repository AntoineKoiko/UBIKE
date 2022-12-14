package ca.ulaval.glo4003.sulvlo.app.exception;

import ca.ulaval.glo4003.exception.domain.HandledException;
import ca.ulaval.glo4003.exception.service.BasicErrorExceptionMapperService;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import jakarta.ws.rs.NotFoundException;

import java.security.InvalidParameterException;
import java.util.List;

@Component(uniqueName = "apiMappingErrorExceptionMapper")
public class ApiMappingErrorExceptionMapper extends BasicErrorExceptionMapperService {
    public ApiMappingErrorExceptionMapper() {
        super(List.of(
                new HandledException(InvalidParameterException.class, 400),
                new HandledException(NotFoundException.class, 404)
        ));
    }
}
