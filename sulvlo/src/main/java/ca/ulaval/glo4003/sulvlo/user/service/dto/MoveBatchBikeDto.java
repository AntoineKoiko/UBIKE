package ca.ulaval.glo4003.sulvlo.user.service.dto;

import java.util.List;

public record MoveBatchBikeDto(List<Integer> bikeLocationNumbers, String stationName) {
}
