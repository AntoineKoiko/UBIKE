package ca.ulaval.glo4003.sulvlo.station.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountException;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountRepository;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Role;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.station.domain.Station;
import ca.ulaval.glo4003.sulvlo.station.domain.StationRepository;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationModeException;
import ca.ulaval.glo4003.sulvlo.user.domain.TechUser;
import ca.ulaval.glo4003.sulvlo.user.domain.UserRepository;
import jakarta.ws.rs.NotFoundException;

@Component(uniqueName = "maintenanceService")
public class MaintenanceService {
	private final UserRepository userRepository;
	private final StationRepository stationRepository;

	private final AccountRepository accountRepository;

	public MaintenanceService(@Autowired(uniqueName = "userRepository") UserRepository userRepository,
	                          @Autowired(uniqueName = "stationRepository") StationRepository stationRepository,
	                          @Autowired(uniqueName = "accountRepository") AccountRepository accountRepository) {
		this.userRepository = userRepository;
		this.stationRepository = stationRepository;
		this.accountRepository = accountRepository;
	}

	public void markNeedRepair(String stationNumber) throws InvalidCreditCardException {
		Station station = stationRepository.findByStationNumber(stationNumber)
				.orElseThrow(() -> new NotFoundException("Invalid station number"));

		station.setInRepairMode();

		userRepository.findUserByType(TechUser.class)
				.forEach(techUser -> techUser.notifyMaintenance(station.getName()));

		stationRepository.update(station);
	}

	public void markOk(String stationNumber, AccountId accountId) throws StationModeException, AccountException {
		Role role = accountRepository.findByAccountId(accountId)
				.map(account -> account.getIdentification().getRole())
				.orElseThrow();

		Station station = stationRepository.findByStationNumber(stationNumber)
				.orElseThrow(() -> new NotFoundException("Invalid station number"));

		station.setInService(role);

		stationRepository.update(station);
	}
}
