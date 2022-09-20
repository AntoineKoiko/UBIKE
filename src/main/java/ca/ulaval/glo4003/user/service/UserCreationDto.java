package ca.ulaval.glo4003.user.service;

import ca.ulaval.glo4003.common.data.object.Email;
import ca.ulaval.glo4003.user.domain.Gender;

import java.time.LocalDate;

public record UserCreationDto(String firstName, String lastName, LocalDate birthDate, Gender gender, String iDUL,
                              Email email,
                              String password) {
}
