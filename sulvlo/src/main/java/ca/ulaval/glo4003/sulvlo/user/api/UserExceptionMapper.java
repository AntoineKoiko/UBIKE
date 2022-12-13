package ca.ulaval.glo4003.sulvlo.user.api;

import ca.ulaval.glo4003.exception.domain.HandledException;
import ca.ulaval.glo4003.exception.service.BasicErrorExceptionMapperService;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.user.domain.exception.LeaseException;

import java.util.List;

@Component(uniqueName = "userExceptionMapper")
public class UserExceptionMapper extends BasicErrorExceptionMapperService {
    public UserExceptionMapper() {
        super(List.of(
                new HandledException(LeaseException.class, 400)
        ));
    }
}
