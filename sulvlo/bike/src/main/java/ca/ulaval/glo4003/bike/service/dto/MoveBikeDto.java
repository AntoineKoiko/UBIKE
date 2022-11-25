package ca.ulaval.glo4003.bike.service.dto;

import java.util.List;

public record MoveBikeDto(String stationName,
                          List<Integer> locationsNumber) {
}
