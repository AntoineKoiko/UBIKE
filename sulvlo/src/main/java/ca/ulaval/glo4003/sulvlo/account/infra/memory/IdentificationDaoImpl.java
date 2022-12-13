package ca.ulaval.glo4003.sulvlo.account.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationDao;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationInfraDto;

import java.util.List;

@Component(uniqueName = "identificationDao")
public class IdentificationDaoImpl implements IdentificationDao {
    private final List<IdentificationInfraDto> identificationInfraDtos;

    public IdentificationDaoImpl(
            @Autowired(uniqueName = "identificationInfraDtos") List<IdentificationInfraDto> identificationInfraDtos) {
        this.identificationInfraDtos = identificationInfraDtos;
    }

    @Override
    public IdentificationInfraDto findByIdul(Idul idul) {
        return identificationInfraDtos.stream()
                .filter(identificationDto -> identificationDto.idul().equals(idul))
                .findFirst().orElse(null);
    }

    @Override
    public void save(IdentificationInfraDto identificationInfraDto) {
        identificationInfraDtos.add(identificationInfraDto);
    }

    @Override
    public List<IdentificationInfraDto> findAll() {
        return identificationInfraDtos;
    }

    @Override
    public void update(IdentificationInfraDto identificationInfraDto) {
        identificationInfraDtos.remove(findByIdul(identificationInfraDto.idul()));
        identificationInfraDtos.add(identificationInfraDto);
    }
}
