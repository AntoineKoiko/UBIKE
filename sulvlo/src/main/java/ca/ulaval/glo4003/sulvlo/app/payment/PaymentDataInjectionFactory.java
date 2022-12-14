package ca.ulaval.glo4003.sulvlo.app.payment;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;
import ca.ulaval.glo4003.sulvlo.payment.infra.BasicPassOrderInfraDto;
import ca.ulaval.glo4003.sulvlo.payment.infra.InvoiceInfraDto;
import ca.ulaval.glo4003.sulvlo.payment.infra.PaymentInfoInfraDto;

import java.util.ArrayList;
import java.util.List;

@InjectionFactory
public class PaymentDataInjectionFactory {
    @Component(uniqueName = "invoiceInfraDtos")
    public List<InvoiceInfraDto> createInvoices() {
        return new ArrayList<>();
    }

    @Component(uniqueName = "basicPassOrderInfraDtos")
    public List<BasicPassOrderInfraDto> createBasicPassOrderInfraDtos() {
        return new ArrayList<>();
    }

    @Component(uniqueName = "paymentInfoInfraDtos")
    public List<PaymentInfoInfraDto> createPaymentInfoInfraDtos() {
        return new ArrayList<>();
    }
}
