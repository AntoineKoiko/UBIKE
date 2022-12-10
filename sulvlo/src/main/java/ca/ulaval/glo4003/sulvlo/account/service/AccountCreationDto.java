package ca.ulaval.glo4003.sulvlo.account.service;



import ca.ulaval.glo4003.sulvlo.account.domain.Email;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Gender;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Role;

import java.time.LocalDate;

public record AccountCreationDto(String firstName, String lastName, LocalDate birthDate, Gender gender, Idul idul,
                                 Email email,
                                 String password, Role role) {
}
