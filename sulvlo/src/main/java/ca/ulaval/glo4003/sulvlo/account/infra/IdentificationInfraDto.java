package ca.ulaval.glo4003.sulvlo.account.infra;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.account.domain.ContactInfo;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Gender;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Role;

import java.time.LocalDate;

public record IdentificationInfraDto(String firstName, String lastName, Gender gender, ContactInfo contactInfo,
                                     Idul idul,
                                     Role role, LocalDate birthDate, AccountId accountId) {
}
