package com.ecommerce.paymentservice.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
@Entity
@Table(name="payments")
public class Payment {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,unique=true) private Long orderId;
    @Column(nullable=false,precision=18,scale=2) private BigDecimal amount;
    @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private PaymentStatus status;
    @Column(nullable=false) private Instant createdAt;
    protected Payment(){}
    public Payment(Long orderId,BigDecimal amount,PaymentStatus status){
        this.orderId=orderId;this.amount=amount;this.status=status;this.createdAt=Instant.now();
    }
    public Long getId(){return id;}
    public Long getOrderId(){return orderId;}
    public BigDecimal getAmount(){return amount;}
    public PaymentStatus getStatus(){return status;}
    public Instant getCreatedAt(){return createdAt;}
}
