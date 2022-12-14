package ca.ulaval.glo4003.sulvlo.pass.domain;


import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.BillingAccount;

import java.util.UUID;

@Component(uniqueName = "passFactory")
public class PassFactory {
    public BasicPass createBasicPass(BasicPassOrderDto basicPassOrderDto, BillingAccount billingAccount) {
        return new BasicPass(basicPassOrderDto.term(), basicPassOrderDto.passTimeDuration().getMinutes(),
                basicPassOrderDto.frequency(), basicPassOrderDto.billingType(),
                billingAccount, UUID.randomUUID().toString());
    }
}
