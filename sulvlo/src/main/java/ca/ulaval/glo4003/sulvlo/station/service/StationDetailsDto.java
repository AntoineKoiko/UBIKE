package ca.ulaval.glo4003.sulvlo.station.service;

import ca.ulaval.glo4003.sulvlo.station.domain.StationMode;

public record StationDetailsDto(String stationNumber, String name, StationMode stationMode, String location) {
}
