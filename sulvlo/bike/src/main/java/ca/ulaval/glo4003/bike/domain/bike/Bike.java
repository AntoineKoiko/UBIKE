package ca.ulaval.glo4003.bike.domain.bike;

import ca.ulaval.glo4003.bike.domain.battery.BikeBattery;
import ca.ulaval.glo4003.bike.domain.depot.Depot;
import ca.ulaval.glo4003.bike.domain.lease.Lease;

import java.util.LinkedList;

public class Bike {

	private static final Integer MINIMAL_LEASE_CHARGE = 20;
	private final LinkedList<Lease> leases = new LinkedList<>();
	private final LinkedList<Depot> depots = new LinkedList<>();
	private BikeBattery battery;

	public Bike(float startBatteryLvl) {
		this.battery = new BikeBattery(startBatteryLvl);
	}

	public float computeActualBatteryLvl() {
		if (isInLeasing()) {
			Lease lastLease = leases.getLast();
			Lease leaseTimeNow = new Lease(lastLease.getStart(), lastLease.getUser());
			leaseTimeNow.endNow();
			return this.battery.useBatteryEstimation(leaseTimeNow.computeLeaseTime());
		}
		if (isInDepot()) {
			Depot lastDepot = depots.getLast();
			Depot depotTimeNow = new Depot(lastDepot.getStart(), lastDepot.getUser(), lastDepot.isWithCharge());
			depotTimeNow.endNow();
			return this.battery.chargeBatteryEstimation(depotTimeNow.computeChargeTime());
		}
		return this.battery.getPercentBatteryLvl();
	}

	public boolean isInLeasing() {
		if (leases.size() > 0 && !leases.getLast().hasEnd()) {
			return true;
		}
		return false;
	}

	public boolean isInDepot() {
		if (depots.size() > 0 && !depots.getLast().hasEnd()) {
			return true;
		}
		return false;
	}

	public void deposit(Depot depot) {
		if (isInDepot()) {
			throw new RuntimeException("Bike is already in depot");
		}
		if (leases.size() > 0) {
			leases.getLast().endNow();
			battery.useBattery(leases.getLast().computeLeaseTime());
		}
		depots.add(depot);
	}

	public void lease(Lease lease) {
		if (isInLeasing()) {
			throw new RuntimeException("Bike is already in leasing");
		}
		if (depots.size() > 0) {
			depots.getLast().endNow();
			battery.chargeBattery(depots.getLast().computeChargeTime());
		}
		if (battery.getPercentBatteryLvl() < MINIMAL_LEASE_CHARGE) {
			throw new RuntimeException("Could not lease bike: low battery");
		}
		leases.add(lease);
	}
}
