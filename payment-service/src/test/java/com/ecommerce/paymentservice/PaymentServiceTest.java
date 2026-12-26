package com.ecommerce.paymentservice;
import com.ecommerce.paymentservice.client.OrderClient;
import com.ecommerce.paymentservice.dto.PaymentRequest;
import com.ecommerce.paymentservice.entity.*;
import com.ecommerce.paymentservice.repository.PaymentRepository;
import com.ecommerce.paymentservice.service.PaymentService;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
class PaymentServiceTest {
  @Test void approvedAndFailedPaymentsUpdateOrders() {
    PaymentRepository repo=mock(PaymentRepository.class);
    OrderClient orders=mock(OrderClient.class);
    PaymentService service=new PaymentService(repo,orders);
    when(repo.findByOrderId(anyLong())).thenReturn(Optional.empty());
    when(repo.save(any(Payment.class))).thenAnswer(i -> i.getArgument(0));
    when(orders.get(1L)).thenReturn(new OrderClient.OrderView(1L,new BigDecimal("300.00"),"PENDING"));
    when(orders.get(2L)).thenReturn(new OrderClient.OrderView(2L,new BigDecimal("100.00"),"PENDING"));
    assertEquals(PaymentStatus.SUCCESS,service.process(new PaymentRequest(1L,true)).getStatus());
    verify(orders).updateStatus(1L,"CONFIRMED");
    assertEquals(PaymentStatus.FAILED,service.process(new PaymentRequest(2L,false)).getStatus());
    verify(orders).updateStatus(2L,"PAYMENT_FAILED");
  }
}
