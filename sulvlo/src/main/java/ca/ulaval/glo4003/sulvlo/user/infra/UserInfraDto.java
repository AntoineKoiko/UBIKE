package ca.ulaval.glo4003.sulvlo.user.infra;

import ca.ulaval.glo4003.sulvlo.auth.domain.Token;

import java.util.List;
import java.util.Optional;

public record UserInfraDto(String accountUniqueId, List<String> ownedBikeSerialNumbers, Optional<Token> token) {
}
