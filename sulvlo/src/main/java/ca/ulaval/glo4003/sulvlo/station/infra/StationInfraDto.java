package ca.ulaval.glo4003.sulvlo.station.infra;

import ca.ulaval.glo4003.sulvlo.station.domain.StationMode;

public record StationInfraDto(BikeRackInfraDto bikeRackInfraDto, String location, String name,
                              StationMode stationMode, String stationNumber) {
}
