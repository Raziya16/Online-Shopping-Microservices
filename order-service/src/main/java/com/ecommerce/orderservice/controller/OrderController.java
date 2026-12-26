package com.ecommerce.orderservice.controller;
import com.ecommerce.orderservice.dto.*;
import com.ecommerce.orderservice.entity.ShoppingOrder;
import com.ecommerce.orderservice.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;
    public OrderController(OrderService service){this.service=service;}
    @PostMapping public ResponseEntity<ShoppingOrder> place(@Valid @RequestBody PlaceOrderRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.place(request));
    }
    @GetMapping public List<ShoppingOrder> all(){return service.all();}
    @GetMapping("/{id}") public ShoppingOrder get(@PathVariable Long id){return service.get(id);}
    @PutMapping("/{id}/status") public ShoppingOrder status(@PathVariable Long id,@Valid @RequestBody StatusRequest request){
        return service.changeStatus(id,request.status());
    }
}
