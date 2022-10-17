package ca.ulaval.glo4003.station.domain;

import ca.ulaval.glo4003.bike.domain.bike.Bike;
import ca.ulaval.glo4003.bike.domain.interaction.Depot;
import ca.ulaval.glo4003.bike.domain.interaction.Lease;
import ca.ulaval.glo4003.user.domain.User;

import java.security.InvalidParameterException;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Station {
	private final Map<Integer, BikeLocation> bikeLocationsMap;

	private final String location;
	private final String name;

	private final Integer capacity;

	private final Boolean withCharge;

	public Station(String location, String name, Integer capacity, Set<BikeLocation> bikeLocations,
	               boolean withCharge) {
		this.location = location;
		this.name = name;
		this.capacity = capacity;
		this.bikeLocationsMap =
				bikeLocations.stream().collect(Collectors.toMap(BikeLocation::getNumber, Function.identity()));
		this.withCharge = withCharge;
	}

	public String getLocation() {
		return location;
	}

	public String getName() {
		return name;
	}

	public Bike leaseBike(Integer bikeLocationNumber, User user) {
		BikeLocation bikeLocation = getBikeLocationAt(bikeLocationNumber);
		if (bikeLocation.hasBike()) {
			throw new InvalidParameterException("Couldn't lease, bikeLocation is empty");
		}
		Lease lease = new Lease(LocalDateTime.now(), user);
		Bike bike = bikeLocation.getBike();
		bike.lease(lease);
		bikeLocation.removeBike();
		return bike;
	}

	private BikeLocation getBikeLocationAt(Integer bikeLocationNumber) {
		if (!bikeLocationsMap.containsKey(bikeLocationNumber)) {
			throw new InvalidParameterException("Invalid bikeLocation number");
		}
		return bikeLocationsMap.get(bikeLocationNumber);
	}

	public void deposeBike(Integer emplacementNumber, User user, Bike bike) {
		BikeLocation bikeLocation = getBikeLocationAt(emplacementNumber);
		if (!bikeLocation.hasBike()) {
			throw new InvalidParameterException("Couldn't depose, bikeLocation is not empty");
		}
		Depot depot = new Depot(LocalDateTime.now(), user, withCharge);
		bike.deposit(depot); //TODO deplacer dans le service de leaseBike
		bikeLocation.addBike(bike);
	}
}
