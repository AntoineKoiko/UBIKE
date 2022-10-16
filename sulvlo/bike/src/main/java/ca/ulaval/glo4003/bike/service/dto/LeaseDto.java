/**
 *
 */
package ca.ulaval.glo4003.bike.service.dto;

public record LeaseDto(String stationName,
                       Integer locationNumber,
                       String activationCode) {
}
