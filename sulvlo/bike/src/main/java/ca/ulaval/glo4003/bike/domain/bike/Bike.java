package ca.ulaval.glo4003.bike.domain.bike;

import ca.ulaval.glo4003.bike.domain.bike.battery.BikeBattery;
import ca.ulaval.glo4003.bike.domain.interaction.*;
import ca.ulaval.glo4003.user.domain.User;

import java.security.InvalidParameterException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class Bike {

	private static final double MINIMAL_LEASE_CHARGE = 0.2;

	private final List<UserBikeInteraction> userBikeInteractions;
	private final BikeBattery bikeBattery;

	private final String id;

	public Bike(BikeBattery bikeBattery, List<UserBikeInteraction> userBikeInteractions) {
		this.id = UUID.randomUUID().toString();
		this.userBikeInteractions = userBikeInteractions;
		this.bikeBattery = bikeBattery;
	}

	public String getId() {
		return id;
	}

	public void deposit(Depot depot) {
		if (isInDepot()) {
			throw new InvalidParameterException("Bike is already in depot");
		}
		fetchLastInteraction().ifPresent(UserBikeInteraction::endNow);
		userBikeInteractions.add(depot);
	}

	public boolean isInDepot() {
		return fetchLastInteraction().filter(Depot.class::isInstance).isPresent();
	}

	private Optional<UserBikeInteraction> fetchLastInteraction() {
		return userBikeInteractions.stream().reduce((first, second) -> second);
	}

	public void repair(Reparation repair) {
		if (!isInDepot()) {
			throw new RuntimeException("Bike is not in depot");
		}
		fetchLastInteraction().ifPresent(UserBikeInteraction::endNow);
		userBikeInteractions.add(repair);
	}

	public void lease(Lease lease) {
		if (isInLeasing()) {
			throw new InvalidParameterException("Bike is already in leasing");
		}
		if (isInRepair()) {
			throw new InvalidParameterException("Station is in repair mode");
		}
		if (this.computeBatteryCharge() < MINIMAL_LEASE_CHARGE) {
			throw new InvalidParameterException("Could not lease bike: low bikeBattery");
		}
		fetchLastInteraction().ifPresent(UserBikeInteraction::endNow);
		userBikeInteractions.add(lease);
	}

	public boolean isInLeasing() {
		return fetchLastInteraction().filter(Lease.class::isInstance).isPresent();
	}

	public boolean isInRepair() {
		return fetchLastInteraction().filter(Reparation.class::isInstance).isPresent();
	}

	public double computeBatteryCharge() {
		return bikeBattery.computeCharge(userBikeInteractions);
	}

	public void moveBike(TechnicianLease technicianLease) {
		if (isInLeasing()) {
			throw new InvalidParameterException("bike is in leasing mode");
		}
		if (!isInRepair()) {
			throw new InvalidParameterException("station is not in repair mode");
		}
		fetchLastInteraction().ifPresent(UserBikeInteraction::endNow);
		userBikeInteractions.add(technicianLease);
	}

	public boolean isInLeasingFor(User user) {
		return fetchLastInteraction().filter(Lease.class::isInstance).filter(lease -> lease.getUser().equals(user))
				.isPresent();
	}
}
