package ca.ulaval.glo4003.bike.domain.bike;

import ca.ulaval.glo4003.bike.domain.battery.BikeBattery;
import ca.ulaval.glo4003.bike.domain.depot.Depot;
import ca.ulaval.glo4003.bike.domain.lease.Lease;

import java.time.LocalDateTime;
import java.util.LinkedList;

public class Bike {

	private static final Integer MINIMAL_LEASE_CHARGE = 20;
	private final LinkedList<Lease> leases = new LinkedList<>();
	private final LinkedList<Depot> depots = new LinkedList<>();
	private BikeBattery battery;

	public Bike(float startBatteryLvl) {
		this.battery = new BikeBattery(startBatteryLvl);
	}

	public float getBatteryLvl() {
		if (isInLeasing()) {
			Lease lastLease = leases.getLast();
			Lease leaseTimeNow = new Lease(lastLease.getStart(), lastLease.getUser());
			leaseTimeNow.setEnd(LocalDateTime.now());
			return this.battery.useBatteryEstimation(leaseTimeNow.computeLeaseTime());
		}
		if (isInDepot()) {
			Depot lastDepot = depots.getLast();
			Depot depotTimeNow = new Depot(lastDepot.getStart(), lastDepot.getUser(), lastDepot.getWithCharge());
			depotTimeNow.setEnd(LocalDateTime.now());
			return this.battery.chargeBatteryEstimation(depotTimeNow.computeChargeTime());
		}
		return this.getBatteryLvl();
	}

	public void deposit(Depot depot) {
		if (isInDepot()) {
			throw new RuntimeException("Bike is already in depot");
		}
		if (leases.size() > 0) {
			leases.getLast().setEnd(depot.getStart());
			battery.useBattery(leases.getLast().computeLeaseTime());
		}
		depots.add(depot);
	}

	public boolean isInDepot() {
		if (depots.size() > 0 && depots.getLast().getEnd() == null) {
			return true;
		}
		return false;
	}

	public void lease(Lease lease) {
		if (isInLeasing()) {
			throw new RuntimeException("Bike is already in leasing");
		}
		if (depots.size() > 0) {
			depots.getLast().setEnd(lease.getStart());
			battery.chargeBattery(depots.getLast().computeChargeTime());
		}
		if (battery.getPercentBatteryLvl() < MINIMAL_LEASE_CHARGE) {
			throw new RuntimeException("Could not lease bike: low battery");
		}
		leases.add(lease);
	}

	public boolean isInLeasing() {
		if (leases.size() > 0 && leases.getLast().getEnd() == null) {
			return true;
		}
		return false;
	}
}
