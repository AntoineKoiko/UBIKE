package ca.ulaval.glo4003.sulvlo.bike.external;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.bike.domain.BikeBatteryHub;

@Component(uniqueName = "bikeBatteryHub")
public class BikeBatteryHubSimulator implements BikeBatteryHub {
    private static final double INITIAL_CHARGE_PERCENT = 0.8;
    private final BikeInteractionRepository bikeInteractionRepository;


    public BikeBatteryHubSimulator(@Autowired(uniqueName = "bikeInteractionRepository") BikeInteractionRepository bikeInteractionRepository) {
        this.bikeInteractionRepository = bikeInteractionRepository;
    }

    public double computeCharge(String bikeSerialNumber) {
        double computedCharge = INITIAL_CHARGE_PERCENT;
        for (BikeInteraction interaction : bikeInteractionRepository.findByBikeSerialNumber(bikeSerialNumber)) {
            computedCharge = computedCharge - computeMaximumDischarge(interaction, computedCharge);
            computedCharge = computedCharge + computeMaximumCharge(interaction, computedCharge);
        }
        return computedCharge;
    }

    private double computeMaximumDischarge(BikeInteraction interaction, double computedCharge) {
        double discharge = (interaction.computeDischargeTimeMinutes() * 0.5) / 100; //todo mettre 0.5 dans attribute private static final
        if (computedCharge - discharge <= 0) {
            return computedCharge;
        } else {
            return discharge;
        }
    }

    private double computeMaximumCharge(BikeInteraction interaction, double computedCharge) {
        double charge = (interaction.computeChargeTimeMinutes() * 0.2) / 100; //todo mettre 0.2 dans attribute private static final
        if (charge + computedCharge >= 1) {
            return 1 - computedCharge;
        } else {
            return charge;
        }
    }
}
