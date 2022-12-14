package ca.ulaval.glo4003.sulvlo.user.service.dto;

import java.util.Map;

public record ReturnBatchBikeDto(Map<String, Integer> locationNumberByBikeSerialNumbers, String toStationName) {
}
