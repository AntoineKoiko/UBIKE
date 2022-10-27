package ca.ulaval.glo4003.auth.infra;

import ca.ulaval.glo4003.auth.domain.Auth;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.token.domain.TokenRepository;

import java.util.Map;
import java.util.Optional;

@Component(uniqueName = "authRepository")
public class AuthRepositoryImplInMemory implements TokenRepository<Auth> {
	private final Map<String, Auth> auths;

	public AuthRepositoryImplInMemory(@Autowired(uniqueName = "auths") Map<String, Auth> auths) {
		this.auths = auths;
	}

	@Override
	public void save(Auth auth) {
		auths.putIfAbsent(auth.tokenNumber(), auth);
	}

	@Override
	public Auth findByTokenNumberWithHolderNumber(String tokenNumber, String holderNumber) {
		return Optional.ofNullable(auths.get(tokenNumber))
				.filter(auth -> auth.getUser().identification().getIDUL().getValue().equals(holderNumber)).orElse(null);
	}
}
