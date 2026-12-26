package com.ecommerce.userservice.repository;
import com.ecommerce.userservice.entity.ShopUser;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<ShopUser, Long> {}
