package ca.ulaval.glo4003.station.domain;

import ca.ulaval.glo4003.bike.domain.bike.Bike;
import ca.ulaval.glo4003.bike.domain.depot.Depot;
import ca.ulaval.glo4003.bike.domain.lease.Lease;
import ca.ulaval.glo4003.user.domain.User;

import java.security.InvalidParameterException;
import java.time.LocalDateTime;
import java.util.Map;

public class Station {
	private final Map<Integer, Emplacement> emplacementMap;

	private final String location;
	private final String name;

	private final Integer capacity;

	private Boolean withCharge;

	public Station(String location, String name, Integer capacity, Map<Integer, Emplacement> emplacementMap,
	               Boolean withCharge) {
		this.location = location;
		this.name = name;
		this.capacity = capacity;
		this.emplacementMap = emplacementMap;
		this.withCharge = withCharge;
	}

	public String getLocation() {
		return location;
	}

	public String getName() {
		return name;
	}

	public Integer findAvailableEmplacement() {
		for (int i = 1; i <= capacity; i++) {
			if (!emplacementMap.get(i).hasBike()) {
				return i;
			}
		}
		return -1;
	}

	public void leaseBike(Integer emplacementNumber, User user) {
		Emplacement emplacement = validateEmplacement(emplacementNumber, false);
		Bike bike = emplacement.removeBike();
		Lease lease = new Lease(LocalDateTime.now(), user);
		bike.lease(lease);
	}

	private Emplacement validateEmplacement(Integer emplacementNumber, boolean isAvailable) {
		if (!emplacementMap.containsKey(emplacementNumber)) {
			throw new InvalidParameterException("Invalid emplacement number");
		}
		Emplacement emplacement = emplacementMap.get(emplacementNumber);
		if (emplacement.hasBike() == isAvailable) {
			throw new InvalidParameterException(
					String.format("Emplacement not valid: is %s empty", isAvailable ? "not" : ""));
		}
		return emplacement;
	}

	public void depotBike(Integer emplacementNumber, User user, Bike bike) {
		Emplacement emplacement = validateEmplacement(emplacementNumber, true);
		emplacement.addBike(bike);
		Depot depot = new Depot(LocalDateTime.now(), user, withCharge);
		bike.deposit(depot);
	}
}
