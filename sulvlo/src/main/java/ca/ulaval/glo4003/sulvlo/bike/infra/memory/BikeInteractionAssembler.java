package ca.ulaval.glo4003.sulvlo.bike.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.bike.external.BikeInteraction;
import ca.ulaval.glo4003.sulvlo.trip.domain.Reason;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDto;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
@Component(uniqueName = "bikeInteractionAssembler")
public class BikeInteractionAssembler {
    List<BikeInteraction> fromDto(List<TripDto> tripDtos){
        //todo manque la notion de si la station est en maintenance dans les is withCharge
        List<BikeInteraction> allBikesInteractions = new ArrayList<>();
        List<BikeInteraction> sortedInteractions = tripDtos.stream()
                .map(tripDto -> new BikeInteraction(tripDto.start(), tripDto.end(), false, computeIsWithDischarge(tripDto)))
                .sorted(Comparator.comparing(BikeInteraction::getStart).reversed())
                .toList();

        for (int i = 0; i < sortedInteractions.size(); i++) {
            if (i != sortedInteractions.size() - 1){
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

    private boolean computeIsWithDischarge(TripDto tripDto) {
        return tripDto.reason().equals(Reason.LEASE);
    }
}
