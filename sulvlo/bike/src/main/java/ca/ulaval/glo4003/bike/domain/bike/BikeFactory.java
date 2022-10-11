package ca.ulaval.glo4003.bike.domain.bike;

import ca.ulaval.glo4003.locator.domain.annotation.Component;

@Component(uniqueName = "bikeFactory")
public class BikeFactory {

	public Bike createBike(Integer initialChargePercent) {
		return new Bike(initialChargePercent);
	}
}
