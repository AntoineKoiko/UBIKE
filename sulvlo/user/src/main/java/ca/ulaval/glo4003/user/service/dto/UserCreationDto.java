package ca.ulaval.glo4003.user.service.dto;

import ca.ulaval.glo4003.user.domain.Email;
import ca.ulaval.glo4003.user.domain.Gender;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.Role;

import java.time.LocalDate;

public record UserCreationDto(String firstName, String lastName, LocalDate birthDate, Gender gender, Idul idul,
                              Email email,
                              String password, Role role) {
}
