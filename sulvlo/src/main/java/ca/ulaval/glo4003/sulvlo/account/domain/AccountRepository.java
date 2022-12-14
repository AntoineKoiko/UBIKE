package ca.ulaval.glo4003.sulvlo.account.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

import java.util.Optional;

public interface AccountRepository {
    Optional<Account> findByIdul(Idul idul);
    void save(Account account);
    void update(Account account);
}
