package ca.ulaval.glo4003.payment.infra;

import ca.ulaval.glo4003.payment.domain.info.PaymentInfo;
import ca.ulaval.glo4003.payment.domain.info.PaymentInfoRepository;
import ca.ulaval.glo4003.payment.domain.info.method.CreditCard;
import ca.ulaval.glo4003.user.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class PaymentInfoRepositoryInMemoryImplTest {
    private Map<String, PaymentInfo> paymentInfos;
    private PaymentInfoRepository paymentInfoRepository;

    @BeforeEach
    void setup() {
        paymentInfos = new HashMap<>();
        paymentInfoRepository = new PaymentInfoRepositoryInMemoryImpl(paymentInfos);
    }

    @Test
    void givenPaymentInfo_whenSavePaymentInfo_tehnObjectInMemory() {
        //given
        PaymentInfo paymentInfo = getAnyPaymentInfo();
        //when
        paymentInfoRepository.save(paymentInfo);
        //then
        assertTrue(paymentInfos.containsValue(paymentInfo));
    }

    PaymentInfo getAnyPaymentInfo() {
        Email email = new Email("non@gmail.com");
        LoginInfo loginInfo = new LoginInfo(email, "124");
        Idul idul = new Idul("AUJON1");
        ContactInfo contactInfo = new ContactInfo(email, Language.FR);
        Identification identification = new Identification("jean", "lessage", LocalDate.now(),
                Gender.MALE, idul, contactInfo);
        User user = new User(loginInfo, identification);
        CreditCard creditCard = Mockito.mock(CreditCard.class);
        return new PaymentInfo(user, creditCard, "42");
    }

    @Test
    void givenSavedPaymentInfo_whenFindByUser_thenGetPaymentInfo() {
        //given
        PaymentInfo paymentInfo = getAnyPaymentInfo();
        paymentInfoRepository.save(paymentInfo);;
        //when
        List<PaymentInfo> foundPayments = paymentInfoRepository.findByUser(paymentInfo.user());
        //tehn
        assertTrue(foundPayments.contains(paymentInfo));
    }

    @Test
    void givenNotSavedPaymentInfo_whenFindByUser_thenGetEmptyList() {
        //given
        PaymentInfo paymentInfo = getAnyPaymentInfo();
        //when
        List<PaymentInfo> foundPayments = paymentInfoRepository.findByUser(paymentInfo.user());
        //then
        assertTrue(foundPayments.isEmpty());
    }

    @Test
    void givenSavedPaymentInfo_whenFindByPaymentInfoNumber_thenGetPaymentInfo() {
        //given
        PaymentInfo paymentInfo = getAnyPaymentInfo();
        paymentInfoRepository.save(paymentInfo);
        //when
        PaymentInfo foundPayment = paymentInfoRepository.findByPaymentInfoNumber(paymentInfo.paymentInfoNumber());
        //then
        assertEquals(foundPayment, paymentInfo);
    }

    @Test
    void givenNotSavedPaymentInfo_whenFindByPaymentInfoNumber_thenThrow() {
        //given
        PaymentInfo paymentInfo = getAnyPaymentInfo();
        //when
        Executable findByInfoNumberExc  = () -> paymentInfoRepository.findByPaymentInfoNumber(paymentInfo.paymentInfoNumber());
        //then
        assertThrows(RuntimeException.class, findByInfoNumberExc);
    }
}