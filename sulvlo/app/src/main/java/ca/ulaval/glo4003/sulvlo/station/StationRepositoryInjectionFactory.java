package ca.ulaval.glo4003.sulvlo.station;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.station.domain.Station;
import ca.ulaval.glo4003.station.domain.StationFactory;
import ca.ulaval.glo4003.station.service.StationDto;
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
			//TODO trouver une meilleur clé pour la map -> peux etre pas unique
			return Arrays.stream(stationDto).map(stationFactory::createStation)
					.collect(Collectors.toMap(Station::getLocation, station -> station));
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
}
