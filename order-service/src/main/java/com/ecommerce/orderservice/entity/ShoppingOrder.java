package com.ecommerce.orderservice.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
@Entity
@Table(name="shopping_orders")
public class ShoppingOrder {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private Long userId;
    @Column(nullable=false) private Long productId;
    @Column(nullable=false) private int quantity;
    @Column(nullable=false,precision=18,scale=2) private BigDecimal totalAmount;
    @Enumerated(EnumType.STRING) @Column(nullable=false,length=30) private OrderStatus status;
    @Column(nullable=false) private Instant createdAt;
    protected ShoppingOrder() {}
    public ShoppingOrder(Long userId,Long productId,int quantity,BigDecimal totalAmount) {
        this.userId=userId; this.productId=productId; this.quantity=quantity;
        this.totalAmount=totalAmount; this.status=OrderStatus.PENDING; this.createdAt=Instant.now();
    }
    public Long getId(){return id;}
    public Long getUserId(){return userId;}
    public Long getProductId(){return productId;}
    public int getQuantity(){return quantity;}
    public BigDecimal getTotalAmount(){return totalAmount;}
    public OrderStatus getStatus(){return status;}
    public void setStatus(OrderStatus status){this.status=status;}
    public Instant getCreatedAt(){return createdAt;}
}
