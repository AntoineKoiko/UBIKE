package ca.ulaval.glo4003.bike.domain.bike;

import ca.ulaval.glo4003.bike.domain.bike.battery.BikeBattery;
import ca.ulaval.glo4003.bike.domain.bike.interaction.Depot;
import ca.ulaval.glo4003.bike.domain.bike.interaction.Lease;
import ca.ulaval.glo4003.bike.domain.bike.interaction.UserBikeInteraction;
import ca.ulaval.glo4003.user.domain.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class Bike {

	private static final double MINIMAL_LEASE_CHARGE = 0.2;

	private final List<UserBikeInteraction> userBikeInteractions;
	private final BikeBattery bikeBattery;
	private String lastUnlockCode;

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

	private double computeBatteryCharge() {
		return bikeBattery.computeCharge(userBikeInteractions);
	}

	public String generateUnlockCode() {
		lastUnlockCode = UUID.randomUUID().toString();
		return lastUnlockCode;
	}

	public boolean isInLeasingFor(User user) {
		return fetchLastInteraction().filter(Lease.class::isInstance).filter(lease -> lease.getUser().equals(user))
				.isPresent();
	}
}
