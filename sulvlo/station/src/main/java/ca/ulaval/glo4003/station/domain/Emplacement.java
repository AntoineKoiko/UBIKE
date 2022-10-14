package ca.ulaval.glo4003.station.domain;

import ca.ulaval.glo4003.bike.domain.bike.Bike;
import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;

public class Emplacement {

	private Bike bike;
	private Integer stationPosition;

	public Emplacement(Integer stationPosition, Bike bike) {
		this.stationPosition = stationPosition;
		this.bike = bike;
	}

	public Emplacement(Integer number) {
		this.stationPosition = number;
		this.bike = null;
	}

	@Override
	public int hashCode() {
		return new HashCodeBuilder(17, 37).append(stationPosition).toHashCode();
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		final Emplacement emplacement = (Emplacement) o;
		return new EqualsBuilder().append(stationPosition, emplacement.stationPosition).isEquals();
	}

	public Bike removeBike() {
		if (!hasBike()) {
			throw new RuntimeException("Couldn't remove bike, emplacement is empty");
		}
		Bike tmpBike = bike;
		bike = null;
		return tmpBike;
	}

	public boolean hasBike() {
		if (bike == null) {
			return false;
		}
		return true;
	}

	public void addBike(Bike bike) {
		if (hasBike()) {
			throw new RuntimeException("Couldn't add bike, emplacement is not empty");
		}
		this.bike = bike;
	}
}
