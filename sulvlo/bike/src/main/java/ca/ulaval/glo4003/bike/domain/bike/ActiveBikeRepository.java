package ca.ulaval.glo4003.bike.domain.bike;

public interface ActiveBikeRepository {

	void save(Bike bike);

	boolean contains(Bike bike);
}
