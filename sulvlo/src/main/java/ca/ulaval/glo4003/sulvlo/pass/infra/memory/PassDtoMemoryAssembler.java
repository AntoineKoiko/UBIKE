package ca.ulaval.glo4003.sulvlo.pass.infra.memory;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.pass.domain.BasicPass;
import ca.ulaval.glo4003.sulvlo.pass.domain.WhitePass;
import ca.ulaval.glo4003.sulvlo.pass.infra.BasicPassInfraDto;
import ca.ulaval.glo4003.sulvlo.pass.infra.WhitePassInfraDto;

public class PassDtoMemoryAssembler {

	public WhitePassInfraDto toDto(WhitePass whitePass, AccountId accountId) {
		return new WhitePassInfraDto(accountId, whitePass.passNumber());
	}

	public BasicPassInfraDto toDto(BasicPass basicPass, AccountId accountId) {
		return new BasicPassInfraDto(basicPass.term(), basicPass.freeTimeDurationMinutes(), basicPass.frequency(),
				basicPass.billingType(), accountId, basicPass.passNumber());
	}
}
