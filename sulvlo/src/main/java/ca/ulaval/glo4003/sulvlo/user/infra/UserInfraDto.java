package ca.ulaval.glo4003.sulvlo.user.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;

import java.util.List;
import java.util.Optional;

public record UserInfraDto(Idul idul, List<String> ownedBikeSerialNumbers, Optional<Token> token) {
}
