package ca.ulaval.glo4003.sulvlo.pass.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;


public interface PassWalletRepository {
    PassWallet findByIdul(Idul idul);

    void update(PassWallet passWallet);
}
