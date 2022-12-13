package ca.ulaval.glo4003.sulvlo.user.domain;


public record LeaseUserBikeDto(String leaseTokenNumber, String fromStationName, Integer bikeLocationNumber) {
}
