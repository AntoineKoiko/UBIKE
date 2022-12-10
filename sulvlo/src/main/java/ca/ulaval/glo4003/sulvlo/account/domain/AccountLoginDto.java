package ca.ulaval.glo4003.sulvlo.account.domain;


import ca.ulaval.glo4003.sulvlo.account.domain.Email;

public record AccountLoginDto(Email email, String password) {
}
