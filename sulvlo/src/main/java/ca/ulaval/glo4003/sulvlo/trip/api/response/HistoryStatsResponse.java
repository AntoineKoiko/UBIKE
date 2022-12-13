package ca.ulaval.glo4003.sulvlo.trip.api.response;

public class HistoryStatsResponse {
    private Long totalTripTime;
    private Double averageTripTime;
    private Long numberOfTrips;
    private String favoriteStation;

    public Long getTotalTripTime() {
        return totalTripTime;
    }

    public void setTotalTripTime(Long totalTripTime) {
        this.totalTripTime = totalTripTime;
    }

    public Double getAverageTripTime() {
        return averageTripTime;
    }

    public void setAverageTripTime(Double averageTripTime) {
        this.averageTripTime = averageTripTime;
    }

    public Long getNumberOfTrips() {
        return numberOfTrips;
    }

    public void setNumberOfTrips(Long numberOfTrips) {
        this.numberOfTrips = numberOfTrips;
    }

    public String getFavoriteStation() {
        return favoriteStation;
    }

    public void setFavoriteStation(String favoriteStation) {
        this.favoriteStation = favoriteStation;
    }
}
