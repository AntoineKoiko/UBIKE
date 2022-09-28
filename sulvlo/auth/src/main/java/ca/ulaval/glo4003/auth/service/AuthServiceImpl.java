package ca.ulaval.glo4003.auth.service;

import ca.ulaval.glo4003.auth.domain.Auth;
import ca.ulaval.glo4003.auth.domain.AuthRepository;
import ca.ulaval.glo4003.injection.domain.annotation.Autowired;
import ca.ulaval.glo4003.injection.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.AuthTokenService;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Component(uniqueName = "authService")
public class AuthServiceImpl implements AuthTokenService, AuthValidationService {
    private static final int TOKEN_MAX_VALID_MINUTES = 60;
    private final AuthRepository authRepository;

    public AuthServiceImpl(@Autowired(uniqueName = "authRepository") AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public boolean validateToken(String token, String userId) {
        return !Optional.ofNullable(authRepository.findAuthWithUserId(token, userId)).map(Auth::isExpired).orElse(true);
    }

    public String generateToken(User user) {
        String newToken = UUID.randomUUID().toString();
        authRepository.save(
                new Auth(newToken, TOKEN_MAX_VALID_MINUTES, LocalDateTime.now(), user.identification().getIDUL()));
        return newToken;
    }
}
