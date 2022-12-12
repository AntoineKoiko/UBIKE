package ca.ulaval.glo4003.sulvlo.app.bike;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.sulvlo.bike.infra.BikeInfraDto;

import java.util.ArrayList;
import java.util.List;

@InjectionFactory
public class BikeDataInjectionFactory {
    @Component(uniqueName = "bikeInfraDtos")
    public List<BikeInfraDto> createBikeInfraDtos() {
        return new ArrayList<>();
    }
}
