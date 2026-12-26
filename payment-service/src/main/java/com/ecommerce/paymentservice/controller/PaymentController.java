package com.ecommerce.paymentservice.controller;
import com.ecommerce.paymentservice.dto.PaymentRequest;
import com.ecommerce.paymentservice.entity.Payment;
import com.ecommerce.paymentservice.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/payments")
public class PaymentController{
    private final PaymentService service;
    public PaymentController(PaymentService service){this.service=service;}
    @PostMapping public ResponseEntity<Payment> pay(@Valid @RequestBody PaymentRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.process(request));
    }
    @GetMapping public List<Payment> all(){return service.all();}
    @GetMapping("/{id}") public Payment get(@PathVariable Long id){return service.get(id);}
}
