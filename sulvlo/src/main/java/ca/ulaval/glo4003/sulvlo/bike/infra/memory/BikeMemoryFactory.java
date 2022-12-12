package ca.ulaval.glo4003.sulvlo.bike.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.bike.domain.BikeBatteryHub;
import ca.ulaval.glo4003.sulvlo.bike.infra.BikeInfraDto;

import java.util.UUID;

@Component(uniqueName = "bikeMemoryFactory")
public class BikeMemoryFactory {
    private final BikeBatteryHub bikeBatteryHub;

    public BikeMemoryFactory(@Autowired(uniqueName = "bikeBatteryHub") BikeBatteryHub bikeBatteryHub) {
        this.bikeBatteryHub = bikeBatteryHub;
    }

    public Bike createNewBike() {
        return new Bike(UUID.randomUUID().toString(), bikeBatteryHub);
    }

    public Bike createBike(BikeInfraDto bikeInfraDto) {
        return new Bike(bikeInfraDto.bikeSerialNumber(), bikeBatteryHub);
    }
}
