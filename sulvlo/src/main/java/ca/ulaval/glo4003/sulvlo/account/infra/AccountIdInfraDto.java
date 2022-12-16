package ca.ulaval.glo4003.sulvlo.account.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

import java.util.Optional;

public record AccountIdInfraDto(String uniqueAccountId, Optional<Idul> idul) {
}
