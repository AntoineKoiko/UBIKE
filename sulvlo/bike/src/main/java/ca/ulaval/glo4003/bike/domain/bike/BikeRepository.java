package ca.ulaval.glo4003.bike.domain.bike;

public interface BikeRepository {

	void save(Bike bike);

	boolean contains(Bike bike);
}
