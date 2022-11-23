package ca.ulaval.glo4003.bike.api.response;

import java.util.List;

public class TripSummaryResponse {

	private List<TripResponse> history;
	private Long totalTravelTime;
	private Double averageTravelTime;
	private Integer travelNumber;
	private String favoriteStation;

	public Long getTotalTravelTime() {
		return totalTravelTime;
	}

	public void setTotalTravelTime(Long totalTravelTime) {
		this.totalTravelTime = totalTravelTime;
	}

	public Double getAverageTravelTime() {
		return averageTravelTime;
	}

	public void setAverageTravelTime(Double averageTravelTime) {
		this.averageTravelTime = averageTravelTime;
	}

	public Integer getTravelNumber() {
		return travelNumber;
	}

	public void setTravelNumber(Integer travelNumber) {
		this.travelNumber = travelNumber;
	}

	public List<TripResponse> getHistory() {
		return history;
	}

	public void setHistory(List<TripResponse> history) {
		this.history = history;
	}

	public String getFavoriteStation() {
		return favoriteStation;
	}

	public void setFavoriteStation(String favoriteStation) {
		this.favoriteStation = favoriteStation;
	}
}
