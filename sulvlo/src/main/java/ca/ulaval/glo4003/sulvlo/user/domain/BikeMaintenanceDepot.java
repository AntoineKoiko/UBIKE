package ca.ulaval.glo4003.sulvlo.user.domain;

import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;

import java.util.List;

public interface BikeMaintenanceDepot extends BikeDepot {
    List<Bike> removeBikeForMaintenance(List<Integer> bikeLocationNumbers);
}
