package ca.ulaval.glo4003.sulvlo.bike.external;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

public class BikeInteraction {
    private final LocalDateTime start;
    private final boolean isWithCharge;
    private final boolean isWithDischarge;
    private Optional<LocalDateTime> end;

    public BikeInteraction(LocalDateTime start, LocalDateTime end, boolean isWithCharge, boolean isWithDischarge) {
        this.start = start;
        this.isWithCharge = isWithCharge;
        this.end = Optional.ofNullable(end);
        this.isWithDischarge = isWithDischarge;
    }

    public BikeInteraction(LocalDateTime start, Optional<LocalDateTime> end, boolean isWithCharge, boolean isWithDischarge) {
        this.start = start;
        this.isWithCharge = isWithCharge;
        this.end = end;
        this.isWithDischarge = isWithDischarge;
    }

    public Optional<LocalDateTime> getEnd() {
        return end;
    }

    public long computeChargeTimeMinutes() {
        if (isWithCharge) {
            return computeInteractionTime(ChronoUnit.MINUTES);
        } else {
            return 0;
        }
    }

    public long computeInteractionTime(ChronoUnit chronoUnit) {
        if (hasEnd()) {
            return end.map(endTime -> chronoUnit.between(start, endTime)).orElse(0L);
        } else {
            return chronoUnit.between(start, LocalDateTime.now());
        }
    }

    public Boolean hasEnd() {
        return end.isPresent();
    }

    public long computeDischargeTimeMinutes() {
        if (isWithDischarge) {
            return computeInteractionTime(ChronoUnit.MINUTES);
        } else {
            return 0;
        }
    }

    public LocalDateTime getStart() {
        return start;
    }

}
