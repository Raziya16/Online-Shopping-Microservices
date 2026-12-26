package com.ecommerce.orderservice.service;
import com.ecommerce.orderservice.client.CatalogClient;
import com.ecommerce.orderservice.dto.PlaceOrderRequest;
import com.ecommerce.orderservice.entity.*;
import com.ecommerce.orderservice.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepository repository;
    private final CatalogClient catalog;
    public OrderService(OrderRepository repository,CatalogClient catalog) { this.repository=repository;this.catalog=catalog; }
    public ShoppingOrder place(PlaceOrderRequest request) {
        catalog.verifyUser(request.userId());
        var product=catalog.product(request.productId());
        if(request.quantity()>product.quantity()) throw new ResponseStatusException(HttpStatus.CONFLICT,"Insufficient product stock");
        BigDecimal total=product.price().multiply(BigDecimal.valueOf(request.quantity()));
        return repository.save(new ShoppingOrder(request.userId(),request.productId(),request.quantity(),total));
    }
    public List<ShoppingOrder> all(){return repository.findAll();}
    public ShoppingOrder get(Long id){
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found: "+id));
    }
    public ShoppingOrder changeStatus(Long id,OrderStatus target) {
        ShoppingOrder order=get(id);
        if(order.getStatus()==target) return order; // idempotent status update
        if(order.getStatus()!=OrderStatus.PENDING || target==OrderStatus.PENDING)
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Order status cannot be changed from "+order.getStatus()+" to "+target);
        order.setStatus(target); return repository.save(order);
    }
}
