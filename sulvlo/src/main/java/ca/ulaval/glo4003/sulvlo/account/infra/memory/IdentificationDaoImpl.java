package ca.ulaval.glo4003.sulvlo.account.infra.memory;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationDao;
import ca.ulaval.glo4003.sulvlo.account.infra.IdentificationDto;

import java.util.List;
@Component(uniqueName = "identificationDao")
public class IdentificationDaoImpl implements IdentificationDao {
    private List<IdentificationDto> identificationDtos;

    public IdentificationDaoImpl(@Autowired(uniqueName = "identificationDtos") List<IdentificationDto> identificationDtos) {
        this.identificationDtos = identificationDtos;
    }

    @Override
    public IdentificationDto findByIdul(Idul idul) {
        return identificationDtos.stream().filter(identificationDto -> identificationDto.idul().equals(idul)).findFirst().orElse(null);
    }

    @Override
    public void save(IdentificationDto identificationDto) {
        identificationDtos.add(identificationDto);
    }

    @Override
    public List<IdentificationDto> findAll() {
        return identificationDtos;
    }

    @Override
    public void update(IdentificationDto identificationDto) {
        identificationDtos.remove(findByIdul(identificationDto.idul()));
        identificationDtos.add(identificationDto);
    }
}
