package ca.ulaval.glo4003.sulvlo.station.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Role;
import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.bike.domain.exception.BikeBatteryException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.BikeLocationException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationModeException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationRackException;
import ca.ulaval.glo4003.sulvlo.user.domain.BikeLeaseDepot;
import ca.ulaval.glo4003.sulvlo.user.domain.BikeMaintenanceDepot;

import java.util.ArrayList;
import java.util.List;

public class Station implements BikeMaintenanceDepot, BikeLeaseDepot {
	private final BikeRack bikeRack;
	private final String location;
	private final String name;
	private final String stationNumber;
	private StationMode stationMode;

	public Station(BikeRack bikeRack, String location, String name, StationMode stationMode, String stationNumber) {
		this.bikeRack = bikeRack;
		this.location = location;
		this.name = name;
		this.stationMode = stationMode;
		this.stationNumber = stationNumber;
	}

	public Bike removeBikeForLease(int bikeLocationNumber)
			throws BikeBatteryException, StationModeException, StationRackException, BikeLocationException {
		if (stationMode.equals(StationMode.REPAIR)) {
			throw new StationModeException("Cannot lease in repair mode");
		}

		return bikeRack.removeBike(bikeLocationNumber);
	}

	public List<Bike> removeBikeForMaintenance(List<Integer> bikeLocationNumbers)
			throws BikeBatteryException, StationRackException, BikeLocationException {
		List<Bike> list = new ArrayList<>();
		for (Integer bikeLocationNumber : bikeLocationNumbers) {
			Bike bike = bikeRack.removeBike(bikeLocationNumber);
			list.add(bike);
		}
		return list;
	}

	public void addBike(Bike bike, int bikeLocationNumber)
			throws StationRackException, StationModeException, BikeLocationException {
		if (stationMode.equals(StationMode.REPAIR)) {
			throw new StationModeException("Cannot return bike where station is in repair mode");
		}

		bikeRack.addBike(bikeLocationNumber, bike);
	}

	public void setInRepairMode() {
		this.stationMode = StationMode.REPAIR;
	}

	public void setInService(Role accountRole) throws StationModeException {
		if (!accountRole.equals(Role.TECH)) {
			throw new StationModeException("only tech can set station in service");
		}

		stationMode = StationMode.OK;
	}

	public BikeRack getBikeRack() {
		return bikeRack;
	}

	public String getLocation() {
		return location;
	}

	public String getName() {
		return name;
	}

	public StationMode getStationMode() {
		return stationMode;
	}

	public String getStationNumber() {
		return stationNumber;
	}
}
