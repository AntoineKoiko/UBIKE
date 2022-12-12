package ca.ulaval.glo4003.sulvlo.trip.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;

public interface HistoryRepository {
    History findByIdul(Idul idul);

    void update(History history, Idul idul);
}
