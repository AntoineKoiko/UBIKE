package ca.ulaval.glo4003.sulvlo.bike.external;

import java.util.List;

public interface BikeInteractionRepository {
    List<BikeInteraction> findByBikeSerialNumber(String bikeSerialNumber);
}
