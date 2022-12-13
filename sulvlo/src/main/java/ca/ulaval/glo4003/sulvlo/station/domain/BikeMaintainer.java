package ca.ulaval.glo4003.sulvlo.station.domain;

import ca.ulaval.glo4003.sulvlo.user.domain.BikeMaintenanceDepot;

import java.util.List;

public interface BikeMaintainer extends BikeReturner {
    List<String> maintenanceBike(BikeMaintenanceDepot bikeMaintenanceDepot, String fromStationName, List<Integer> integers);
}
