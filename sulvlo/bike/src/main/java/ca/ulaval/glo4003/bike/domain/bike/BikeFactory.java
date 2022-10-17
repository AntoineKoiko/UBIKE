package ca.ulaval.glo4003.bike.domain.bike;

import ca.ulaval.glo4003.bike.domain.bike.battery.BikeBattery;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

import java.util.ArrayList;

@Component(uniqueName = "bikeFactory")
public class BikeFactory {
	private static final double INITIAL_CHARGE_PERCENT = 0.8;

	public Bike createBike() {
		BikeBattery bikeBattery = new BikeBattery(INITIAL_CHARGE_PERCENT);
		return new Bike(bikeBattery, new ArrayList<>());
	}
}
