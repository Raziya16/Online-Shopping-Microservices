package com.ecommerce.userservice.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name="users")
public class ShopUser {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    @JsonProperty(access=JsonProperty.Access.READ_ONLY)
    private Long id;
    @NotBlank @Size(max=120) @Column(nullable=false,length=120)
    private String name;
    @NotBlank @Email @Size(max=180) @Column(nullable=false,unique=true,length=180)
    private String email;
    @Size(max=30) @Column(length=30)
    private String phone;
    @Size(max=300) @Column(length=300)
    private String address;
    public ShopUser() {}
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name=name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email=email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone=phone; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address=address; }
}
