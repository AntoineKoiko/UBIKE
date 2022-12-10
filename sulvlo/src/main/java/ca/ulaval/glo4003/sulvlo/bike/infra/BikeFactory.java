package ca.ulaval.glo4003.sulvlo.bike.infra;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.bike.domain.BikeBatteryHub;

import java.util.UUID;
@Component(uniqueName = "bikeFactory")
public class BikeFactory {
    private final BikeBatteryHub bikeBatteryHub;

    public BikeFactory(@Autowired(uniqueName = "bikeBatteryHub") BikeBatteryHub bikeBatteryHub) {
        this.bikeBatteryHub = bikeBatteryHub;
    }

    public Bike createBike(){
        return new Bike(UUID.randomUUID().toString(), bikeBatteryHub);
    }
}
