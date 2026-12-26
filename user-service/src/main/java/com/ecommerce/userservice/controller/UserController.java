package com.ecommerce.userservice.controller;
import com.ecommerce.userservice.entity.ShopUser;
import com.ecommerce.userservice.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;
    public UserController(UserService service) { this.service=service; }
    @PostMapping public ResponseEntity<ShopUser> register(@Valid @RequestBody ShopUser user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.register(user));
    }
    @GetMapping public List<ShopUser> all() { return service.all(); }
    @GetMapping("/{id}") public ShopUser get(@PathVariable Long id) { return service.get(id); }
    @PutMapping("/{id}") public ShopUser update(@PathVariable Long id,@Valid @RequestBody ShopUser user) { return service.update(id,user); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id); return ResponseEntity.noContent().build();
    }
}
