package ca.ulaval.glo4003.sulvlo.user.api.request;

import java.util.List;

public class MoveBachBikeRequest {
    private List<Integer> bikeLocationNumbers;
    private String stationName;

    public List<Integer> getBikeLocationNumbers() {
        return bikeLocationNumbers;
    }

    public void setBikeLocationNumbers(List<Integer> bikeLocationNumbers) {
        this.bikeLocationNumbers = bikeLocationNumbers;
    }

    public String getStationName() {
        return stationName;
    }

    public void setStationName(String stationName) {
        this.stationName = stationName;
    }
}
