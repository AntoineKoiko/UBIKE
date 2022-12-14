package ca.ulaval.glo4003.sulvlo.account.service;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Gender;

import java.time.LocalDate;

public record AccountDetailsDto(String lastName, String firstName, LocalDate birthDate, Integer age, Gender gender) {
}
