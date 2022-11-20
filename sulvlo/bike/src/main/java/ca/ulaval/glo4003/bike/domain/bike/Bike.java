package ca.ulaval.glo4003.bike.domain.bike;

import ca.ulaval.glo4003.bike.domain.bike.battery.BikeBattery;
import ca.ulaval.glo4003.bike.domain.interaction.Depot;
import ca.ulaval.glo4003.bike.domain.interaction.Lease;
import ca.ulaval.glo4003.bike.domain.interaction.Reparation;
import ca.ulaval.glo4003.bike.domain.interaction.UserBikeInteraction;
import ca.ulaval.glo4003.user.domain.User;

import java.util.List;
import java.util.Optional;

public class Bike {

	private static final double MINIMAL_LEASE_CHARGE = 0.2;

	private final List<UserBikeInteraction> userBikeInteractions;
	private final BikeBattery bikeBattery;

	public Bike(BikeBattery bikeBattery, List<UserBikeInteraction> userBikeInteractions) {
		this.userBikeInteractions = userBikeInteractions;
		this.bikeBattery = bikeBattery;
	}

	public void deposit(Depot depot) {
		if (isInDepot()) {
			throw new RuntimeException("Bike is already in depot");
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
			throw new RuntimeException("Bike is already in leasing");
		}
		if (this.computeBatteryCharge() < MINIMAL_LEASE_CHARGE) {
			throw new RuntimeException("Could not lease bike: low bikeBattery");
		}
		fetchLastInteraction().ifPresent(UserBikeInteraction::endNow);
		userBikeInteractions.add(lease);
	}

	public boolean isInLeasing() {
		return fetchLastInteraction().filter(Lease.class::isInstance).isPresent();
	}

	public double computeBatteryCharge() {
		return bikeBattery.computeCharge(userBikeInteractions);
	}

	public boolean isInLeasingFor(User user) {
		return fetchLastInteraction().filter(Lease.class::isInstance).filter(lease -> lease.getUser().equals(user))
				.isPresent();
	}
}
