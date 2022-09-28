package ca.ulaval.glo4003.domain;

import java.util.UUID;

public interface PasseRepository {

    void save(Passe passe);

    Passe findById(UUID passeId);
}
