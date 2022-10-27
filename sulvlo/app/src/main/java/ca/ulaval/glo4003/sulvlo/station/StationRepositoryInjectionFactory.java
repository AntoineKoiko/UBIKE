package ca.ulaval.glo4003.sulvlo.station;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.bike.domain.station.Station;
import ca.ulaval.glo4003.bike.domain.station.StationFactory;
import ca.ulaval.glo4003.bike.service.dto.StationDto;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

@InjectionFactory
public class StationRepositoryInjectionFactory {

	private static final ObjectMapper mapper = new ObjectMapper();

	@Component(uniqueName = "stations")
	public Map<String, Station> createStations(
			@Autowired(uniqueName = "stationFactory") StationFactory stationFactory) {
		try (InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream("stations.json")) {
			StationDto[] stationDto = mapper.readValue(in, StationDto[].class);
			return Arrays.stream(stationDto).map(stationFactory::createBikePopulatedStation)
					.collect(Collectors.toMap(Station::getName, station -> station));
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
}
