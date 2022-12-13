package ca.ulaval.glo4003.sulvlo.station.api;

import ca.ulaval.glo4003.exception.domain.HandledException;
import ca.ulaval.glo4003.exception.service.BasicErrorExceptionMapperService;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.BikeLocationException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationModeException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationRackException;

import java.util.List;

@Component(uniqueName = "stationExceptionMapper")
public class StationExceptionMapper extends BasicErrorExceptionMapperService {
    public StationExceptionMapper() {
        super(List.of(
                new HandledException(BikeLocationException.class, 400),
                new HandledException(StationModeException.class, 400),
                new HandledException(StationRackException.class, 400)
        ));
    }
}
