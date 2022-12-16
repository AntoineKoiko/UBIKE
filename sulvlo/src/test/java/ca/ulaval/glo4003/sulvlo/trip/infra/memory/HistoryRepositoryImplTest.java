package ca.ulaval.glo4003.sulvlo.trip.infra.memory;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.trip.domain.History;
import ca.ulaval.glo4003.sulvlo.trip.domain.HistoryRepository;
import ca.ulaval.glo4003.sulvlo.trip.domain.Reason;
import ca.ulaval.glo4003.sulvlo.trip.domain.TripFactory;
import ca.ulaval.glo4003.sulvlo.trip.infra.TripDtoDao;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class HistoryRepositoryImplSmokeTest {
    private HistoryRepository historyRepository;

    @BeforeEach
    void setup() {
        TripDtoDao tripDtoDao = new TripDtoDaoImpl(new ArrayList<>());
        HistoryMemoryFactory historyMemoryFactory = new HistoryMemoryFactory(new TripMemoryFactory(), new TripFactory());
        historyRepository = new HistoryRepositoryImpl(tripDtoDao, historyMemoryFactory, new TripDtoMemoryAssembler());
    }

    @Test
    void givenIdulWithNoHistory_whenFindByIdul_thenAValidHistoryIsFoundWithNoTrip() {
        //given
        Idul idul = new Idul("ANCOU264");
        //when
        History history =  historyRepository.findByAccountId(new AccountId(idul));
        //then
        Assertions.assertEquals(0, history.computeNumberOfTrips());
    }

    @Test
    void givenHistoryWithAddedTrip_whenUpdate_thenHistoryHasAddedTrip() {
        //given
        Idul idul = new Idul("ANCOU264");
        History history =  historyRepository.findByAccountId(new AccountId(idul));
        int oldHistorySize = history.getTrips().size();
        history.addTrip("1234", "PEPS", Reason.LEASE);
        history.endTrip("1234", "PEPS");
        //when
        historyRepository.update(history, new AccountId(idul));
        //then
        Assertions.assertEquals(oldHistorySize + 1,
                historyRepository.findByAccountId(new AccountId(idul)).getTrips().size());
    }

}