package ca.ulaval.glo4003.bike.domain.battery;

public abstract class Battery {
	float percentBatteryLvl;

	protected Battery(float startBatteryLvl) {
		this.percentBatteryLvl = startBatteryLvl;
	}

	public float getPercentBatteryLvl() {
		return percentBatteryLvl;
	}

	public void useBattery(long time) {
		percentBatteryLvl = useBatteryEstimation(time);
	}

	public float useBatteryEstimation(long time) {
		float batteryUse = this.computePercentBatteryUsed(time);

		return correctPercentage(percentBatteryLvl - batteryUse);
	}

	protected abstract float computePercentBatteryUsed(long time);

	private float correctPercentage(float percent) {
		if (percent < 0) {
			return 0;
		}
		if (percent > 100) {
			return 10;
		}
		return percent;
	}

	public void chargeBattery(long time) {
		percentBatteryLvl = chargeBatteryEstimation(time);
	}

	public float chargeBatteryEstimation(long time) {
		float batteryGain = this.computePercentBatteryGain(time);

		return correctPercentage(percentBatteryLvl + batteryGain);
	}

	protected abstract float computePercentBatteryGain(long time);
}
