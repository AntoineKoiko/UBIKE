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

	private final Boolean withCharge = true;

	public Station(String location, String name, Integer capacity, Map<Integer, Emplacement> emplacementMap) {
		this.location = location;
		this.name = name;
		this.capacity = capacity;
		this.emplacementMap = emplacementMap;
	}

	public String getLocation() {
		return location;
	}

	public String getName() {
		return name;
	}

	public Integer findAvailableEmplacement() {
		for (int i = 1; i <= capacity; i++) {
			if (emplacementMap.get(i).isEmpty()) {
				return i;
			}
		}
		return -1;
	}

	public void leaseBike(Integer emplacementNumber, User user) {
		if (!emplacementMap.containsKey(emplacementNumber)) {
			throw new InvalidParameterException("Invalid emplacement number");
		}
		Emplacement emplacement = emplacementMap.get(emplacementNumber);
		if (emplacement.isEmpty()) {
			throw new InvalidParameterException("Couldn't lease, emplacement is empty");
		}
		Bike bike = emplacement.removeBike();
		Lease lease = new Lease(LocalDateTime.now(), user);
		bike.lease(lease);
	}

	public void deposeBike(Integer emplacementNumber, User user, Bike bike) {
		if (!emplacementMap.containsKey(emplacementNumber)) {
			throw new InvalidParameterException("Invalid emplacement number");
		}
		Emplacement emplacement = emplacementMap.get(emplacementNumber);
		if (!emplacement.isEmpty()) {
			throw new InvalidParameterException("Couldn't depose, emplacement is not empty");
		}
		emplacement.addBike(bike);
		Depot depot = new Depot(LocalDateTime.now(), user, withCharge);
		bike.deposit(depot);
	}
}
