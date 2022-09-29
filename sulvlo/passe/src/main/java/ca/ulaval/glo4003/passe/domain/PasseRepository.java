package ca.ulaval.glo4003.passe.domain;

import java.util.List;
import java.util.UUID;

public interface PasseRepository {

    void save(Passe passe);

    Passe findById(UUID passeId);

    List<Passe> findUserPasse(String userId);
}
