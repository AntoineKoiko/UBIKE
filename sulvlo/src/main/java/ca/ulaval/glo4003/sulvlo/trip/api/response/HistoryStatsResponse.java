package ca.ulaval.glo4003.sulvlo.trip.api.response;

public class HistoryStatsResponse {
    private Long totalTripTimeSeconds;
    private Double averageTripTimeSeconds;
    private Long numberOfTrips;
    private String favoriteStation;

    public Long getTotalTripTimeSeconds() {
        return totalTripTimeSeconds;
    }

    public void setTotalTripTimeSeconds(Long totalTripTimeSeconds) {
        this.totalTripTimeSeconds = totalTripTimeSeconds;
    }

    public Double getAverageTripTimeSeconds() {
        return averageTripTimeSeconds;
    }

    public void setAverageTripTimeSeconds(Double averageTripTimeSeconds) {
        this.averageTripTimeSeconds = averageTripTimeSeconds;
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
