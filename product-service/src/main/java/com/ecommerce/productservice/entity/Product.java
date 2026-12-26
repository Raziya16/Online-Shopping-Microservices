package com.ecommerce.productservice.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;

@Entity
@Table(name="products")
public class Product {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    @JsonProperty(access=JsonProperty.Access.READ_ONLY)
    private Long id;
    @NotBlank @Size(max=120) @Column(nullable=false,length=120)
    private String name;
    @Size(max=500) @Column(length=500)
    private String description;
    @NotNull @Positive @Digits(integer=10,fraction=2) @Column(nullable=false,precision=12,scale=2)
    private BigDecimal price;
    @NotNull @PositiveOrZero @Column(nullable=false)
    private Integer quantity;

    public Product() {}
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name=name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description=description; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price=price; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity=quantity; }
}
