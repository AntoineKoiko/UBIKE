package ca.ulaval.glo4003.sulvlo.bike.infra.memory;

import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.bike.domain.BikeBatteryHub;
import ca.ulaval.glo4003.sulvlo.bike.infra.BikeInfraDto;

public class BikeMemoryFactory {
	private final BikeBatteryHub bikeBatteryHub;

	public BikeMemoryFactory(BikeBatteryHub bikeBatteryHub) {
		this.bikeBatteryHub = bikeBatteryHub;
	}

	public Bike createBike(BikeInfraDto bikeInfraDto) {
		return new Bike(bikeInfraDto.bikeSerialNumber(), bikeBatteryHub);
	}
}
