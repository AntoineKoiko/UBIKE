package ca.ulaval.glo4003.auth.infra;

import ca.ulaval.glo4003.auth.domain.Auth;
import ca.ulaval.glo4003.auth.domain.AuthRepository;
import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;

import java.util.Map;
import java.util.Optional;

@Component(uniqueName = "authRepository")
public class AuthRepositoryImplInMemory implements AuthRepository {
    private final Map<String, Auth> auths;

    public AuthRepositoryImplInMemory(@Autowired(uniqueName = "auths") Map<String, Auth> auths) {
        this.auths = auths;
    }

    @Override
    public void save(Auth auth) {
        auths.putIfAbsent(auth.token(), auth);
    }

    @Override
    public Auth findAuthWithUserId(String token, String userId) {
        return Optional.ofNullable(auths.get(token)).filter(auth -> auth.userId().equals(userId)).orElse(null);
    }
}
