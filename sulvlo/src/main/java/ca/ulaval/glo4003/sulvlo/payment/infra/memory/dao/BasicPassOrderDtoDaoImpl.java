package ca.ulaval.glo4003.sulvlo.payment.infra.memory.dao;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.payment.infra.BasicPassOrderDtoDao;
import ca.ulaval.glo4003.sulvlo.payment.infra.BasicPassOrderInfraDto;

import java.util.List;
import java.util.stream.Collectors;

@Component(uniqueName = "basicPassOrderDtoDao")
public class BasicPassOrderDtoDaoImpl implements BasicPassOrderDtoDao {
	private final List<BasicPassOrderInfraDto> basicPassOrderInfraDtos;

	public BasicPassOrderDtoDaoImpl(
			@Autowired(uniqueName = "basicPassOrderInfraDtos") List<BasicPassOrderInfraDto> basicPassOrderInfraDtos) {
		this.basicPassOrderInfraDtos = basicPassOrderInfraDtos;
	}

	@Override
	public List<BasicPassOrderInfraDto> findByAccountIdUniqueId(AccountId accountId) {
		return basicPassOrderInfraDtos.stream()
				.filter(basicPassOrderInfraDto -> basicPassOrderInfraDto.accountId().equals(accountId))
				.collect(Collectors.toList());
	}

	@Override
	public void save(List<BasicPassOrderInfraDto> basicPassOrderInfraDtos) {
		this.basicPassOrderInfraDtos.addAll(basicPassOrderInfraDtos);
	}

	@Override
	public void update(List<BasicPassOrderInfraDto> basicPassOrderInfraDtos) {
		this.basicPassOrderInfraDtos.removeAll(basicPassOrderInfraDtos);
		this.save(basicPassOrderInfraDtos);
	}
}
