package ca.ulaval.glo4003.bike.domain.station;

import ca.ulaval.glo4003.bike.domain.bike.Bike;
import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;

public class BikeLocation {

	private final Integer number;
	private Bike bike;

	public BikeLocation(Integer number, Bike bike) {
		this.number = number;
		this.bike = bike;
	}

	public BikeLocation(Integer number) {
		this.number = number;
		this.bike = null;
	}

	public Bike getBike() {
		return bike;
	}

	@Override
	public int hashCode() {
		return new HashCodeBuilder(17, 37).append(number).toHashCode();
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		final BikeLocation bikeLocation = (BikeLocation) o;
		return new EqualsBuilder().append(number, bikeLocation.number).isEquals();
	}

	public void removeBike() {
		if (!hasBike()) {
			throw new RuntimeException("Couldn't remove bike, emplacement is empty");
		}
		bike = null;
	}

	public boolean hasBike() {
		return bike != null;
	}

	public void addBike(Bike bike) {
		if (hasBike()) {
			throw new RuntimeException("Couldn't add bike, emplacement is not empty");
		}
		this.bike = bike;
	}

	public Integer getNumber() {
		return number;
	}
}
