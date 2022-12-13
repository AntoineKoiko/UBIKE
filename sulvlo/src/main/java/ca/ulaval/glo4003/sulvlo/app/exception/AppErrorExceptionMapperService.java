package ca.ulaval.glo4003.sulvlo.app.exception;

import ca.ulaval.glo4003.exception.domain.HandledException;
import ca.ulaval.glo4003.exception.service.ErrorExceptionMapperService;
import ca.ulaval.glo4003.exception.service.HandledExceptionDto;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.bike.domain.exception.BikeBatteryException;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.DuplicatePassOrderException;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationModeException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationRackException;
import ca.ulaval.glo4003.sulvlo.user.domain.exception.LeaseException;
import jakarta.ws.rs.NotFoundException;

import java.security.InvalidParameterException;
import java.util.List;

@Component(uniqueName = "appErrorExceptionMapperService")
public class AppErrorExceptionMapperService implements ErrorExceptionMapperService {
    //todo mettre dans des mapper propre a chaque domaine dans la couche API
    private static final List<HandledException> appHandledExceptions =
            List.of(
                    new HandledException(InvalidParameterException.class, 400),
                    new HandledException(NotFoundException.class, 404),
                    new HandledException(NoPaymentInfoFound.class, 400),
                    new HandledException(BikeBatteryException.class, 400),
                    new HandledException(DuplicatePassOrderException.class, 400),
                    new HandledException(StationModeException.class, 400),
                    new HandledException(StationRackException.class, 400),
                    new HandledException(LeaseException.class, 400)
            );

    @Override
    public HandledExceptionDto mapToHandledException(Exception exception) {
        return appHandledExceptions.stream()
                .filter(appHandledException -> appHandledException.isApplicableTo(exception))
                .map(appHandledException -> new HandledExceptionDto(appHandledException.getStatus(), exception))
                .findFirst().orElseThrow();
    }

    @Override
    public boolean isSupported(Exception exception) {
        return appHandledExceptions.stream()
                .anyMatch(appHandledException -> appHandledException.isApplicableTo(exception));
    }
}
