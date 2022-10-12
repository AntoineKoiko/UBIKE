package ca.ulaval.glo4003.station.domain;

import ca.ulaval.glo4003.user.domain.User;

import java.security.InvalidParameterException;
import java.util.Map;

public class Station {
	private final Map<Integer, Emplacement> emplacementMap;

	private final String location;
	private final String name;

	private final Integer capacity;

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

	public void leaseBike(Integer emplacementNumber, User user) {
		if (!emplacementMap.containsKey(emplacementNumber)) {
			throw new InvalidParameterException("Invalid emplacement number");
		}
		Emplacement emplacement = emplacementMap.get(emplacementNumber);
		if (emplacement.isEmpty()) {
			throw new InvalidParameterException("Couldn't lease, emplacement is emtpy");
		}
		//Bike bike = emplacement.removeBike();
		Integer bike = emplacement.removeBike();
		//Lease lease = new Lease(LocalDateTime.now(), user);
		//bike.lease(lease);
	}
}
