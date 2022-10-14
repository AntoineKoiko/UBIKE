package ca.ulaval.glo4003.bike.domain.bike;

import ca.ulaval.glo4003.bike.domain.battery.BikeBattery;
import ca.ulaval.glo4003.bike.domain.depot.Depot;
import ca.ulaval.glo4003.bike.domain.lease.Lease;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

import java.util.ArrayList;

@Component(uniqueName = "bikeFactory")
public class BikeFactory {

	private static final Integer defaultInitialBatteryLvl = 80;

	public Bike createBike() {
		BikeBattery bikeBattery = new BikeBattery(defaultInitialBatteryLvl);
		ArrayList<Depot> depots = new ArrayList<>();
		ArrayList<Lease> leases = new ArrayList<>();

		return new Bike(bikeBattery, depots, leases);
	}

	public Bike createBike(Integer initialChargePercent) {
		BikeBattery bikeBattery = new BikeBattery(initialChargePercent);
		ArrayList<Depot> depots = new ArrayList<>();
		ArrayList<Lease> leases = new ArrayList<>();

		return new Bike(bikeBattery, depots, leases);
	}
}
