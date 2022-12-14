package ca.ulaval.glo4003.sulvlo.trip.api.response;

import java.util.List;

public class TripsResponse {
    private List<String> tripNumbers;

    public List<String> getTripNumbers() {
        return tripNumbers;
    }

    public void setTripNumbers(List<String> tripNumbers) {
        this.tripNumbers = tripNumbers;
    }
}
