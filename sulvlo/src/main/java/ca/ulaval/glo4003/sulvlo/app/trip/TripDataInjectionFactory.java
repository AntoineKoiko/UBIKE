package ca.ulaval.glo4003.sulvlo.app.trip;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripInfraDto;

import java.util.ArrayList;
import java.util.List;

@InjectionFactory
public class TripDataInjectionFactory {
    @Component(uniqueName = "tripInfraDtos")
    public List<TripInfraDto> createTrips() {
        return new ArrayList<>();
    }
}
