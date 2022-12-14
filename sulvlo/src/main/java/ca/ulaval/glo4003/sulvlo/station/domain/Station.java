package ca.ulaval.glo4003.sulvlo.station.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Role;
import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationModeException;
import ca.ulaval.glo4003.sulvlo.user.domain.BikeLeaseDepot;
import ca.ulaval.glo4003.sulvlo.user.domain.BikeMaintenanceDepot;

import java.util.List;
import java.util.stream.Collectors;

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

    public Bike removeBikeForLease(int bikeLocationNumber) {
        if (stationMode.equals(StationMode.REPAIR)) {
            throw new StationModeException("Cannot lease in repair mode");
        }

        return bikeRack.removeBike(bikeLocationNumber);
    }

    public List<Bike> removeBikeForMaintenance(List<Integer> bikeLocationNumbers) {
        return bikeLocationNumbers.stream()
                .map(bikeRack::removeBike).collect(Collectors.toList());
    }

    public void addBike(Bike bike, int bikeLocationNumber) {
        if (stationMode.equals(StationMode.REPAIR)) {
            throw new StationModeException("Cannot return bike where station is in repair mode");
        }

        bikeRack.addBike(bikeLocationNumber, bike);
    }

    public void setInRepairMode() {
        this.stationMode = StationMode.REPAIR;
    }

    public void setInService(Role accountRole) {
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
