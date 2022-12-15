package ca.ulaval.glo4003.sulvlo.payment.infra.memory.repository;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.*;
import ca.ulaval.glo4003.sulvlo.payment.infra.InvoiceDtoDao;
import ca.ulaval.glo4003.sulvlo.payment.infra.InvoiceInfraDto;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.assembler.InvoiceMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.factory.BillingAccountMemoryFactory;

import java.util.List;
import java.util.Optional;


public class BillingAccountRepositoryImpl implements BillingAccountRepository {
    private final BillingAccountMemoryFactory billingAccountMemoryFactory;
    private final InvoiceDtoDao invoiceDtoDao;
    private final PaymentInfoRepository paymentInfoRepository;
    private final InvoiceMemoryAssembler invoiceMemoryAssembler;

    public BillingAccountRepositoryImpl(BillingAccountMemoryFactory billingAccountMemoryFactory,
                                        InvoiceDtoDao invoiceDtoDao,
                                        PaymentInfoRepository paymentInfoRepository,
                                        InvoiceMemoryAssembler invoiceMemoryAssembler) {
        this.billingAccountMemoryFactory = billingAccountMemoryFactory;
        this.invoiceDtoDao = invoiceDtoDao;
        this.paymentInfoRepository = paymentInfoRepository;
        this.invoiceMemoryAssembler = invoiceMemoryAssembler;
    }

    @Override
    public BillingAccount findByIdulWithPaymentInfoNumber(Idul idul, String paymentInfoNumber) {
        List<InvoiceInfraDto> invoiceInfraDtos = invoiceDtoDao.findByIdul(idul);
        Optional<PaymentInfo> paymentInfo = paymentInfoRepository.findPaymentInfo(paymentInfoNumber, idul);

        return billingAccountMemoryFactory.createBillingAccount(invoiceInfraDtos, idul, new InvoiceFactory(paymentInfo));
    }

    @Override
    public BillingAccount findAnyByIdul(Idul idul) {
        List<InvoiceInfraDto> invoiceInfraDtos = invoiceDtoDao.findByIdul(idul);
        Optional<PaymentInfo> paymentInfo = paymentInfoRepository.findPaymentInfo(idul).stream().findAny();

        return billingAccountMemoryFactory.createBillingAccount(invoiceInfraDtos, idul, new InvoiceFactory(paymentInfo));
    }

    @Override
    public void update(BillingAccount billingAccount) {
        billingAccount.getInvoices()
                .stream()
                .map(invoice -> invoiceMemoryAssembler.toDto(billingAccount.getIdul(), invoice))
                .forEach(invoiceDtoDao::update);
    }
}
