package ca.ulaval.glo4003.station.domain;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;

public class Emplacement {

	//private Bike bike;
	private Integer bike;
	private Integer number;

	//public Emplacement(Integer number, Bike bike) {
	public Emplacement(Integer number, Integer bike) {
		this.number = number;
		this.bike = bike;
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
		final Emplacement emplacement = (Emplacement) o;
		return new EqualsBuilder().append(number, emplacement.number).isEquals();
	}

	//public Bike removeBike() {
	public Integer removeBike() {
		if (isEmpty()) {
			throw new RuntimeException("Couldn't remove bike, emplacement is empty");
		}
		Integer tmpBike = bike;
		bike = null;
		return tmpBike;
	}

	public boolean isEmpty() {
		if (bike == null) {
			return true;
		}
		return false;
	}

	//public void addBike(Bike bike) {
	public void addBike(Integer bike) {
		if (!isEmpty()) {
			throw new RuntimeException("Couldn't add bike, emplacement is not empty");
		}
		this.bike = bike;
	}
}
