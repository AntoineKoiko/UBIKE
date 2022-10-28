package ca.ulaval.glo4003.order.infra;

import ca.ulaval.glo4003.order.domain.BuyableItem;
import ca.ulaval.glo4003.order.domain.Order;
import ca.ulaval.glo4003.user.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class OrderRepositoryInMemoryImplTest {
    private OrderRepositoryInMemoryImpl orderRepositoryInMemory;
    private  Map<String, Order> orders;

    @BeforeEach
    void setup() {
        orders = new HashMap<>();
        orderRepositoryInMemory = new OrderRepositoryInMemoryImpl(orders);
    }

    @Test
    void givvenAnyOrder_whenSaving_thenGetOrderInMemory() {
       //given
        Order order = getAnyOrder();
       //when
        orderRepositoryInMemory.save(order);
       //then
        assertTrue(orders.containsValue(order));
    }

    private Order getAnyOrder() {
        Email email = new Email("non@gmail.com");
        LoginInfo loginInfo = new LoginInfo(email, "124");
        Idul idul = new Idul("AUJON1");
        ContactInfo contactInfo = new ContactInfo(email, Language.FR);
        Identification identification = new Identification("jean", "lessage", LocalDate.now(),
                Gender.MALE, idul, contactInfo);
        User user = new User(loginInfo, identification);
        List<BuyableItem> buyableItems = Arrays.asList(Mockito.mock(BuyableItem.class), Mockito.mock(BuyableItem.class));
        return new Order("42", buyableItems, user);
    }

    //TODO: findByUserItemHolder

    @Test
    void givvenSavedOrder_whenFindingByOrderNumberAndUser_thenGetOrder() {
        //given
        Order order = getAnyOrder();
        orderRepositoryInMemory.save(order);
        //when
        Order foundOrder = orderRepositoryInMemory.findByOrderNumberAndUser(order.getOrderNumber(), order.getPayee());
        //then
        assertEquals(foundOrder, order);
    }

    @Test
    void givvenNonSavedOrder_whenFindingByOrderNumberAndUser_thenGetNull() {
        //given
        Order order = getAnyOrder();
        //when
        Order foundOrder = orderRepositoryInMemory.findByOrderNumberAndUser(order.getOrderNumber(), order.getPayee());
        //then
        assertNull(foundOrder);
    }

}