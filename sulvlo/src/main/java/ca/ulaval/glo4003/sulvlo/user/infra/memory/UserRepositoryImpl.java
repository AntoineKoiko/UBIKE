package ca.ulaval.glo4003.sulvlo.user.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationDtoDao;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationInfraDto;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.bike.domain.BikeRepository;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWalletRepository;
import ca.ulaval.glo4003.sulvlo.trip.domain.HistoryRepository;
import ca.ulaval.glo4003.sulvlo.user.domain.User;
import ca.ulaval.glo4003.sulvlo.user.domain.UserRepository;
import ca.ulaval.glo4003.sulvlo.user.infra.UserDtoDao;
import ca.ulaval.glo4003.sulvlo.user.infra.UserInfraDto;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component(uniqueName = "userRepository")
public class UserRepositoryImpl implements UserRepository {
	private final HistoryRepository historyRepository;
	private final PassWalletRepository passWalletRepository;
	private final BikeRepository bikeRepository;
	private final IdentificationDtoDao identificationDtoDao;
	private final UserMemoryFactory userMemoryFactory;
	private final UserDtoDao userDtoDao;

	public UserRepositoryImpl(@Autowired(uniqueName = "historyRepository") HistoryRepository historyRepository,
	                          @Autowired(uniqueName = "passWalletRepository") PassWalletRepository passWalletRepository,
	                          @Autowired(uniqueName = "bikeRepository") BikeRepository bikeRepository,
	                          @Autowired(uniqueName = "identificationDtoDao") IdentificationDtoDao identificationDtoDao,
	                          @Autowired(uniqueName = "userMemoryFactory") UserMemoryFactory userMemoryFactory,
	                          @Autowired(uniqueName = "userDtoDao") UserDtoDao userDtoDao) {
		this.historyRepository = historyRepository;
		this.passWalletRepository = passWalletRepository;
		this.bikeRepository = bikeRepository;
		this.identificationDtoDao = identificationDtoDao;
		this.userMemoryFactory = userMemoryFactory;
		this.userDtoDao = userDtoDao;
	}


	@Override
	public User findUserByAccountId(AccountId accountId) {
		Optional<UserInfraDto> userInfraDto = userDtoDao.findByAccountUniqueId(accountId.getUniqueId());
		return userMemoryFactory.createUser(identificationDtoDao.findByAccountId(accountId).role(),
				accountId,
				getBikes(userInfraDto),
				historyRepository.findByAccountId(accountId), getToken(userInfraDto),
				passWalletRepository.findByAccountId(accountId));
	}


	@Override
	public void update(User user) {
		userDtoDao.update(new UserInfraDto(user.getAccountId().getUniqueId(), user.getActiveBikeSerialNumbers(),
				user.getLeaseToken()));

		historyRepository.update(user.getHistory(), user.getAccountId());

		passWalletRepository.update(user.getPassWallet());
	}

	@Override
	public Optional<User> findUserByOwnedBike(String bikeSerialNumber) {
		return userDtoDao.findByBikeSerialNumber(bikeSerialNumber)
				.map(UserInfraDto::accountUniqueId)
				.map(accountUniqueId -> findUserByAccountId(new AccountId(accountUniqueId)));
	}

	@Override
	public <E extends User> List<E> findUserByType(Class<E> clazz) {
		return identificationDtoDao.findAll().stream().map(IdentificationInfraDto::accountId)
				.map(this::findUserByAccountId)
				.filter(clazz::isInstance).map(clazz::cast)
				.collect(Collectors.toList());
	}

	@Override
	public <E extends User> Optional<E> findUserByTypeAndAccountId(Class<E> clazz, AccountId accountId) {
		return findUserByType(clazz).stream().filter(user -> user.getAccountId().equals(accountId)).findFirst();
	}

	private List<Bike> getBikes(Optional<UserInfraDto> userInfraDto) {
		return userInfraDto.map(dto ->
				dto.ownedBikeSerialNumbers().stream()
						.map(bikeRepository::findBySerialNumber)
						.filter(Optional::isPresent)
						.map(Optional::get)
						.collect(Collectors.toList())).orElse(new ArrayList<>());
	}

	private Optional<Token> getToken(Optional<UserInfraDto> userInfraDto) {
		Optional<Token> token;
		if (userInfraDto.isPresent()) {
			token = userInfraDto.get().token();
		} else {
			token = Optional.empty();
		}
		return token;
	}

}
