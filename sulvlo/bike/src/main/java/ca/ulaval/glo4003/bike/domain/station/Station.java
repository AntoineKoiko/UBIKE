package ca.ulaval.glo4003.bike.domain.station;

import ca.ulaval.glo4003.bike.domain.bike.Bike;
import ca.ulaval.glo4003.bike.domain.interaction.Depot;
import ca.ulaval.glo4003.bike.domain.interaction.Reparation;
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
	private final Integer capacity; //todo include capacity in add and remove bike
	private final Boolean withCharge;
	private Boolean isInRepair;

	public Station(String location, String name, Integer capacity, Set<BikeLocation> bikeLocations,
	               boolean withCharge) {
		this.location = location;
		this.name = name;
		this.capacity = capacity;
		this.bikeLocationsMap =
				bikeLocations.stream().collect(Collectors.toMap(BikeLocation::getNumber, Function.identity()));
		this.withCharge = withCharge;
		this.isInRepair = false;
	}

	public Boolean getInRepair() {
		return isInRepair;
	}

	public Integer getCapacity() {
		return capacity;
	}

	public String getLocation() {
		return location;
	}

	public String getName() {
		return name;
	}

	public Bike removeBike(Integer bikeLocationNumber) {
		BikeLocation bikeLocation = getBikeLocationAt(bikeLocationNumber);
		if (!bikeLocation.hasBike()) {
			throw new InvalidParameterException("Couldn't lease, bikeLocation is empty");
		}
		Bike bike = bikeLocation.getBike();
		bikeLocation.removeBike();
		return bike;
	}

	private BikeLocation getBikeLocationAt(Integer bikeLocationNumber) {
		if (!bikeLocationsMap.containsKey(bikeLocationNumber)) {
			throw new InvalidParameterException("Invalid bikeLocation number");
		}
		return bikeLocationsMap.get(bikeLocationNumber);
	}

	public void addBike(Integer emplacementNumber, Bike bike) {
		if (isInRepair) {
			throw new InvalidParameterException("cannot return bike: station is in repair mode");
		}
		BikeLocation bikeLocation = getBikeLocationAt(emplacementNumber);
		if (bikeLocation.hasBike()) {
			throw new InvalidParameterException("Couldn't depose, bikeLocation is not empty");
		}
		bikeLocation.addBike(bike);
	}

	public Boolean locationHasBike(Integer locationNumber) {
		return getBikeLocationAt(locationNumber).hasBike();
	}

	public Boolean isWithCharge() {
		return withCharge;
	}

	public void setInRepairMode(User technician) {
		LocalDateTime reparationTime = LocalDateTime.now();

		for (Integer location : bikeLocationsMap.keySet()) {
			Bike bike = bikeLocationsMap.get(location).getBike();
			if (bike != null) {
				bike.repair(new Reparation(reparationTime, technician));
			}
		}
		isInRepair = true;
	}

	public void setInService(User technician) {
		LocalDateTime reparationEndTime = LocalDateTime.now();

		for (Integer location : bikeLocationsMap.keySet()) {
			Bike bike = bikeLocationsMap.get(location).getBike();
			if (bike != null) {
				bike.deposit(new Depot(reparationEndTime, technician, true));
			}
		}
		isInRepair = false;
	}
}
