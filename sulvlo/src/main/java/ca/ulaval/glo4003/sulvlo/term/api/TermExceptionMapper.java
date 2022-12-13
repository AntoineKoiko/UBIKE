package ca.ulaval.glo4003.sulvlo.term.api;

import ca.ulaval.glo4003.exception.domain.HandledException;
import ca.ulaval.glo4003.exception.service.BasicErrorExceptionMapperService;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.term.domain.TermValidationException;

import java.util.List;

@Component(uniqueName = "termExceptionMapper")
public class TermExceptionMapper extends BasicErrorExceptionMapperService {
    public TermExceptionMapper() {
        super(List.of(
                new HandledException(TermValidationException.class, 400)
        ));
    }
}
