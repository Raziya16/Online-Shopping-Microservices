package com.ecommerce.paymentservice.service;
import com.ecommerce.paymentservice.client.OrderClient;
import com.ecommerce.paymentservice.dto.PaymentRequest;
import com.ecommerce.paymentservice.entity.*;
import com.ecommerce.paymentservice.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class PaymentService {
    private final PaymentRepository repository;
    private final OrderClient orders;
    public PaymentService(PaymentRepository repository,OrderClient orders){this.repository=repository;this.orders=orders;}
    public Payment process(PaymentRequest request){
        PaymentStatus result=request.approved()?PaymentStatus.SUCCESS:PaymentStatus.FAILED;
        var existing=repository.findByOrderId(request.orderId());
        Payment payment;
        if(existing.isPresent()) {
            payment=existing.get();
            if(payment.getStatus()!=result) throw new ResponseStatusException(HttpStatus.CONFLICT,"This order already has a different payment result");
        } else {
            var order=orders.get(request.orderId());
            if(!"PENDING".equals(order.status())) throw new ResponseStatusException(HttpStatus.CONFLICT,"Only pending orders can be paid");
            payment=repository.save(new Payment(order.id(),order.totalAmount(),result));
        }
        // A repeated identical request retries the status update if the network previously failed.
        orders.updateStatus(payment.getOrderId(),payment.getStatus()==PaymentStatus.SUCCESS?"CONFIRMED":"PAYMENT_FAILED");
        return payment;
    }
    public List<Payment> all(){return repository.findAll();}
    public Payment get(Long id){return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Payment not found: "+id));}
}
