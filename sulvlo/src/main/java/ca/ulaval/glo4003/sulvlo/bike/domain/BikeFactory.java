package ca.ulaval.glo4003.sulvlo.bike.domain;

import java.util.UUID;

public class BikeFactory {
	private final BikeBatteryHub bikeBatteryHub;

	public BikeFactory(BikeBatteryHub bikeBatteryHub) {
		this.bikeBatteryHub = bikeBatteryHub;
	}

	public Bike createBike() {
		return new Bike(UUID.randomUUID().toString(), bikeBatteryHub);
	}
}
