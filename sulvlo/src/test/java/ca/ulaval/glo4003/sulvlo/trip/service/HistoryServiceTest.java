/**
 * 
 */
package ca.ulaval.glo4003.sulvlo.trip.service;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Identification;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.trip.domain.History;
import ca.ulaval.glo4003.sulvlo.trip.domain.HistoryRepository;
import ca.ulaval.glo4003.sulvlo.trip.domain.Trip;

public class HistoryServiceTest {
	@Mock
	private HistoryRepository historyRepository;

	@InjectMocks
	private HistoryService historyService;

	@Test
	public void givenIdulAndtripId_whenfetchTripDetails_thenReturnTripDto() {

	}

	@Test
	public void givenIdul_whenFetchingAllTripNumbers_thenReturnTripNumbers() {

	}

	@Test
	public void givenIdul_whenComputingHistoryStats_thenReturnHistoryStatsDto() {

	}

	private Idul mockIdul() {
		Identification identification = Mockito.mock(Identification.class);
		Mockito.when(identification.getIdul()).thenReturn(new Idul("SEBEV"));
		return new Idul("SEBEV");
	}

}
