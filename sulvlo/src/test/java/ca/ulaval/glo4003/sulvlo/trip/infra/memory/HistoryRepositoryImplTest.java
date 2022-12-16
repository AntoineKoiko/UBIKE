package ca.ulaval.glo4003.sulvlo.trip.infra.memory;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.trip.domain.*;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDtoDao;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.getAccountId;

class HistoryRepositoryImplSmokeTest {
	private HistoryRepository historyRepository;

	@BeforeEach
	void setup() {
		TripDtoDao tripDtoDao = new TripDtoDaoImpl(new ArrayList<>());
		HistoryMemoryFactory historyMemoryFactory =
				new HistoryMemoryFactory(new TripMemoryFactory(), new TripFactory());
		historyRepository = new HistoryRepositoryImpl(tripDtoDao, historyMemoryFactory, new TripDtoMemoryAssembler());
	}

	@Test
	void givenIdulWithNoHistory_whenFindByIdul_thenAValidHistoryIsFoundWithNoTrip() {
		//given
		AccountId accountId = getAccountId();
		//when
		History history = historyRepository.findByAccountId(accountId);
		//then
		Assertions.assertEquals(0, history.computeNumberOfTrips());
	}

	@Test
	void givenHistoryWithAddedTrip_whenUpdate_thenHistoryHasAddedTrip() throws TripException {
		//given
		AccountId accountId = getAccountId();
		History history = historyRepository.findByAccountId(accountId);
		int oldHistorySize = history.getTrips().size();
		history.addTrip("1234", "PEPS", Reason.LEASE);
		history.endTrip("1234", "PEPS");
		//when
		historyRepository.update(history, accountId);
		//then
		Assertions.assertEquals(oldHistorySize + 1,
				historyRepository.findByAccountId(accountId).getTrips().size());
	}

}