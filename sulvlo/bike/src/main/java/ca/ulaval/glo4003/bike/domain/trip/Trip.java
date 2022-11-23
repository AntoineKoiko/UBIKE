package ca.ulaval.glo4003.bike.domain.trip;

import ca.ulaval.glo4003.bike.domain.interaction.Lease;
import ca.ulaval.glo4003.bike.domain.station.Station;
import ca.ulaval.glo4003.user.domain.User;

import java.time.LocalDateTime;

public class Trip extends Lease {
	private final Station fromStation;
	private Station toStation;

	public Trip(LocalDateTime start, User user, Station fromStation) {
		super(start, user);
		this.fromStation = fromStation;
		this.toStation = null;
	}

	public Station getFromStation() {
		return fromStation;
	}

	public Station getToStation() {
		return toStation;
	}

	public void endNowAtStation(Station toStation) {
		this.endNow();
		this.toStation = toStation;
	}
}
