/**
 *
 */
package ca.ulaval.glo4003.station.service.dto;

public record LeaseDto(String stationName,
                       Integer locationNumber,
                       String activationCode) {
}
