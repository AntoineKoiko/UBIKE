package ca.ulaval.glo4003.sulvlo.account.api;

import ca.ulaval.glo4003.exception.domain.HandledException;
import ca.ulaval.glo4003.exception.service.BasicErrorExceptionMapperService;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountException;

import java.util.List;

@Component(uniqueName = "accountExceptionMapper")
public class AccountExceptionMapper extends BasicErrorExceptionMapperService {
    public AccountExceptionMapper() {
        super(List.of(
                new HandledException(AccountException.class, 400)
        ));
    }
}
