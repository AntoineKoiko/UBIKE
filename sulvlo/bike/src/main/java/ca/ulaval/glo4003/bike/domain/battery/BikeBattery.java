package ca.ulaval.glo4003.bike.domain.battery;

public class BikeBattery extends Battery {

	public BikeBattery(float startBatteryLvl) {
		super(startBatteryLvl);
	}

	@Override
	protected float computePercentBatteryUsed(long time) {
		return (float) ((float) time * 0.5);
	}

	@Override
	protected float computePercentBatteryGain(long time) {
		return (float) ((float) time * 0.2);
	}
}
