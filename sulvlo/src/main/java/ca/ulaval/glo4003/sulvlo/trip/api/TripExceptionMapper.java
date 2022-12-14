package ca.ulaval.glo4003.sulvlo.trip.api;

import ca.ulaval.glo4003.exception.domain.HandledException;
import ca.ulaval.glo4003.exception.service.BasicErrorExceptionMapperService;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.trip.domain.TripException;

import java.util.List;

@Component(uniqueName = "tripExceptionMapper")
public class TripExceptionMapper extends BasicErrorExceptionMapperService {
    public TripExceptionMapper() {
        super(List.of(
                new HandledException(TripException.class, 400)
        ));
    }
}
