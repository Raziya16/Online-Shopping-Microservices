package com.ecommerce.orderservice;
import com.ecommerce.orderservice.client.CatalogClient;
import com.ecommerce.orderservice.dto.PlaceOrderRequest;
import com.ecommerce.orderservice.entity.ShoppingOrder;
import com.ecommerce.orderservice.entity.OrderStatus;
import com.ecommerce.orderservice.repository.OrderRepository;
import com.ecommerce.orderservice.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
class OrderServiceTest {
  @Test void calculatesTotalAndChecksStock() {
    OrderRepository repository=mock(OrderRepository.class);
    CatalogClient catalog=mock(CatalogClient.class);
    when(catalog.product(2L)).thenReturn(new CatalogClient.ProductView(2L,new BigDecimal("150.00"),3));
    when(repository.save(any(ShoppingOrder.class))).thenAnswer(i -> i.getArgument(0));
    OrderService service=new OrderService(repository,catalog);
    var order=service.place(new PlaceOrderRequest(1L,2L,2));
    assertEquals(new BigDecimal("300.00"),order.getTotalAmount());
    assertEquals(OrderStatus.PENDING,order.getStatus());
    assertThrows(ResponseStatusException.class,() -> service.place(new PlaceOrderRequest(1L,2L,4)));
  }
}
