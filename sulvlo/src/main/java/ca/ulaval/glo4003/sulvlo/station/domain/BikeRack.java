package ca.ulaval.glo4003.sulvlo.station.domain;

import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.bike.domain.exception.BikeBatteryException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.BikeLocationException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationRackException;

import java.util.Set;

public class BikeRack {
	private final Set<BikeLocation> bikeLocations;

	public BikeRack(Set<BikeLocation> bikeLocations) {
		this.bikeLocations = bikeLocations;
	}

	public Bike removeBike(int bikeLocationNumber)
			throws BikeBatteryException, StationRackException, BikeLocationException {
		BikeLocation bikeLocation = getBikeLocationAt(bikeLocationNumber);
		Bike bike = bikeLocation.removeBike();
		bike.validateLease();
		return bike;
	}

	private BikeLocation getBikeLocationAt(int bikeLocationNumber) throws StationRackException {
		return bikeLocations.stream()
				.filter(bikeLocation -> bikeLocation.getNumber().equals(bikeLocationNumber))
				.findFirst().orElseThrow(() -> new StationRackException("Nothing can be found at this locationNumber"));
	}

	public void addBike(int emplacementNumber, Bike bike) throws StationRackException, BikeLocationException {
		BikeLocation bikeLocation = getBikeLocationAt(emplacementNumber);

		if (bikeLocation.hasBike()) {
			throw new StationRackException("Couldn't depose, bikeLocation is not empty");
		}

		bikeLocation.addBike(bike);
	}

	public Set<BikeLocation> getBikeLocations() {
		return bikeLocations;
	}
}
