package ca.ulaval.glo4003.sulvlo.bike.api;

import ca.ulaval.glo4003.exception.domain.HandledException;
import ca.ulaval.glo4003.exception.service.BasicErrorExceptionMapperService;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.bike.domain.exception.BikeBatteryException;

import java.util.List;

@Component(uniqueName = "bikeExceptionMapper")
public class BikeExceptionMapper extends BasicErrorExceptionMapperService {
    public BikeExceptionMapper() {
        super(List.of(
                new HandledException(BikeBatteryException.class, 400)
        ));
    }
}
