package ca.ulaval.glo4003.bike.infra;

import ca.ulaval.glo4003.bike.domain.station.Station;
import ca.ulaval.glo4003.bike.domain.station.StationRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
class StationRepositoryInMemoryImplTest {
	private StationRepository stationRepository;
	private Map<String, Station> stationsByName;

	@BeforeEach
	void givenStationRepository() {
		stationsByName = new HashMap<>();
		stationRepository = new StationRepositoryInMemoryImpl(stationsByName);
	}

	@Test
	void givenAnyStation_whenFindStationByName_thenStationIsFoundByName() {
		//given
		Station station = Mockito.mock(Station.class);
		String anyName = UUID.randomUUID().toString();
		stationsByName.put(anyName, station);
		//when
		Station stationByName = stationRepository.findStationByName(anyName);
		//then
		Assertions.assertEquals(station, stationByName);
	}

	@Test
	void givenAnyStation_whenFetchAllStation_thenStationsContainsAllStation() {
		//given
		Station station = Mockito.mock(Station.class);
		String anyName = UUID.randomUUID().toString();
		stationsByName.put(anyName, station);
		//when
		List<Station> stations = stationRepository.fetchAllStation();
		//then
		Assertions.assertTrue(stations.contains(station));
	}
}