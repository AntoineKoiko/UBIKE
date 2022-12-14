package ca.ulaval.glo4003.sulvlo.user.api.request;

import java.util.Map;

public class ReturnBatchBikeRequest {
    private Map<String, Integer> locationNumberByBikeSerialNumbers;
    private String toStationName;

    public Map<String, Integer> getLocationNumberByBikeSerialNumbers() {
        return locationNumberByBikeSerialNumbers;
    }

    public void setLocationNumberByBikeSerialNumbers(Map<String, Integer> locationNumberByBikeSerialNumbers) {
        this.locationNumberByBikeSerialNumbers = locationNumberByBikeSerialNumbers;
    }

    public String getToStationName() {
        return toStationName;
    }

    public void setToStationName(String toStationName) {
        this.toStationName = toStationName;
    }
}
