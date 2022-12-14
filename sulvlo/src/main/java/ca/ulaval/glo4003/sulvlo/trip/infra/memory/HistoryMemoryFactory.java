package ca.ulaval.glo4003.sulvlo.trip.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.trip.domain.History;
import ca.ulaval.glo4003.sulvlo.trip.domain.Trip;
import ca.ulaval.glo4003.sulvlo.trip.domain.TripFactory;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripInfraDto;

import java.util.List;
import java.util.stream.Collectors;

@Component(uniqueName = "historyMemoryFactory")
public class HistoryMemoryFactory {
    private final TripMemoryFactory tripMemoryFactory;
    private final TripFactory tripFactory;

    public HistoryMemoryFactory(@Autowired(uniqueName = "tripMemoryFactory") TripMemoryFactory tripMemoryFactory,
                                @Autowired(uniqueName = "tripFactory") TripFactory tripFactory) {
        this.tripMemoryFactory = tripMemoryFactory;
        this.tripFactory = tripFactory;
    }

    public History createHistory(List<TripInfraDto> tripInfraDtos) {
        List<Trip> trips = tripInfraDtos.stream().map(tripMemoryFactory::createTrip).collect(Collectors.toList());
        return new History(trips, tripFactory);
    }
}
