package ca.ulaval.glo4003.sulvlo.trip.infra.memory;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.trip.domain.History;
import ca.ulaval.glo4003.sulvlo.trip.domain.HistoryRepository;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDtoDao;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripInfraDto;

import java.util.List;

public class HistoryRepositoryImpl implements HistoryRepository {
	private final TripDtoDao tripDtoDao;
	private final HistoryMemoryFactory historyMemoryFactory;
	private final TripDtoMemoryAssembler tripDtoMemoryAssembler;

	public HistoryRepositoryImpl(TripDtoDao tripDtoDao,
	                             HistoryMemoryFactory historyMemoryFactory,
	                             TripDtoMemoryAssembler tripDtoMemoryAssembler) {
		this.tripDtoDao = tripDtoDao;
		this.historyMemoryFactory = historyMemoryFactory;
		this.tripDtoMemoryAssembler = tripDtoMemoryAssembler;
	}

	@Override
	public History findByAccountId(AccountId accountId) {
		List<TripInfraDto> tripInfraDtos = tripDtoDao.findByUniqueAccountId(accountId.getUniqueId());
		return historyMemoryFactory.createHistory(tripInfraDtos);
	}

	@Override
	public void update(History history, AccountId accountId) {
		tripDtoMemoryAssembler.toDto(history.getTrips(), accountId)
				.forEach(tripDtoDao::update);
	}
}
