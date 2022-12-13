package ca.ulaval.glo4003.sulvlo.bike.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.bike.external.BikeInteraction;
import ca.ulaval.glo4003.sulvlo.trip.domain.Reason;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripInfraDto;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Component(uniqueName = "bikeInteractionMemoryAssembler")
public class BikeInteractionMemoryAssembler {
    List<BikeInteraction> fromDto(List<TripInfraDto> tripInfraDtos) {
        List<BikeInteraction> allBikesInteractions = new ArrayList<>();
        List<BikeInteraction> sortedInteractions = tripInfraDtos.stream()
                .map(tripDto -> new BikeInteraction(tripDto.start(), tripDto.end(), false, computeIsWithDischarge(tripDto)))
                .sorted(Comparator.comparing(BikeInteraction::getStart).reversed())
                .toList();

        for (int i = 0; i < sortedInteractions.size(); i++) {
            if (i != sortedInteractions.size() - 1) {
                allBikesInteractions.add(new BikeInteraction(sortedInteractions.get(i).getEnd().get(),
                        sortedInteractions.get(i + 1).getStart(), true, false));
            } else if (i == sortedInteractions.size() - 1 && sortedInteractions.get(i).hasEnd()) {
                allBikesInteractions
                        .add(new BikeInteraction(sortedInteractions.get(i).getEnd().get(), Optional.empty(), true, false));
            }
        }
        allBikesInteractions.addAll(sortedInteractions);
        return allBikesInteractions;
    }

    private boolean computeIsWithDischarge(TripInfraDto tripInfraDto) {
        return tripInfraDto.reason().equals(Reason.LEASE);
    }
}
