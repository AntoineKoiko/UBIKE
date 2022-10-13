package ca.ulaval.glo4003.bike.domain.bike;

import ca.ulaval.glo4003.bike.domain.battery.Battery;
import ca.ulaval.glo4003.bike.domain.depot.Depot;
import ca.ulaval.glo4003.bike.domain.lease.Lease;

import java.util.LinkedList;
import java.util.List;

public class Bike {

	private static final Integer MINIMAL_LEASE_CHARGE = 20;
	private List<Lease> leases;
	private List<Depot> depots;
	private Battery battery;

	public Bike(Battery battery, List<Depot> depots, List<Lease> leases) {
		this.depots = depots;
		this.leases = leases;
		this.battery = battery;
	}

	private  <E> E getLastItem(List<E> list){
		if (list.size() == 0) {
			return null;
		}
		return list.get(list.size() - 1);
	}

	public float computeActualBatteryLvl() {
		if (isInLeasing()) {
			Lease lastLease = getLastItem(leases);
			Lease leaseTimeNow = new Lease(lastLease.getStart(), lastLease.getUser());
			leaseTimeNow.endNow();
			return this.battery.useBatteryEstimation(leaseTimeNow.computeLeaseTime());
		}
		if (isInDepot()) {
			Depot lastDepot = getLastItem(depots);
			Depot depotTimeNow = new Depot(lastDepot.getStart(), lastDepot.getUser(), lastDepot.isWithCharge());
			depotTimeNow.endNow();
			return this.battery.chargeBatteryEstimation(depotTimeNow.computeChargeTime());
		}
		return this.battery.getPercentBatteryLvl();
	}

	public boolean isInLeasing() {
		if (leases.size() > 0 && !getLastItem(leases).hasEnd()) {
			return true;
		}
		return false;
	}

	public boolean isInDepot() {
		if (depots.size() > 0 && !getLastItem(depots).hasEnd()) {
			return true;
		}
		return false;
	}

	public void deposit(Depot depot) {
		if (isInDepot()) {
			throw new RuntimeException("Bike is already in depot");
		}
		if (leases.size() > 0) {
			getLastItem(leases).endNow();
			battery.useBattery(getLastItem(leases).computeLeaseTime());
		}
		depots.add(depot);
	}

	public void lease(Lease lease) {
		if (isInLeasing()) {
			throw new RuntimeException("Bike is already in leasing");
		}
		if (depots.size() > 0) {
			getLastItem(depots).endNow();
			battery.chargeBattery(getLastItem(depots).computeChargeTime());
		}
		if (battery.getPercentBatteryLvl() < MINIMAL_LEASE_CHARGE) {
			throw new RuntimeException("Could not lease bike: low battery");
		}
		leases.add(lease);
	}
}
