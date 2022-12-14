package ca.ulaval.glo4003.sulvlo.trip.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.trip.domain.History;
import ca.ulaval.glo4003.sulvlo.trip.domain.HistoryRepository;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDtoDao;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripInfraDto;

import java.util.List;

@Component(uniqueName = "historyRepository")
public class HistoryRepositoryImpl implements HistoryRepository {
    private final TripDtoDao tripDtoDao;
    private final HistoryMemoryFactory historyMemoryFactory;
    private final TripDtoMemoryAssembler tripDtoMemoryAssembler;

    public HistoryRepositoryImpl(@Autowired(uniqueName = "tripDtoDao") TripDtoDao tripDtoDao,
                                 @Autowired(uniqueName = "historyMemoryFactory") HistoryMemoryFactory historyMemoryFactory,
                                 @Autowired(uniqueName = "tripDtoMemoryAssembler") TripDtoMemoryAssembler tripDtoMemoryAssembler) {
        this.tripDtoDao = tripDtoDao;
        this.historyMemoryFactory = historyMemoryFactory;
        this.tripDtoMemoryAssembler = tripDtoMemoryAssembler;
    }

    @Override
    public History findByIdul(Idul idul) {
        List<TripInfraDto> tripInfraDtos = tripDtoDao.findByIdul(idul);
        return historyMemoryFactory.createHistory(tripInfraDtos);
    }

    @Override
    public void update(History history, Idul idul) {
        tripDtoMemoryAssembler.toDto(history.getTrips(), idul)
                .forEach(tripDtoDao::update);
    }
}
