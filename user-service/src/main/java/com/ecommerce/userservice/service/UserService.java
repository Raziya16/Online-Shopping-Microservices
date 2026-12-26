package com.ecommerce.userservice.service;
import com.ecommerce.userservice.entity.ShopUser;
import com.ecommerce.userservice.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@Service
public class UserService {
    private final UserRepository repository;
    public UserService(UserRepository repository) { this.repository=repository; }
    public ShopUser register(ShopUser user) { return repository.save(user); }
    public List<ShopUser> all() { return repository.findAll(); }
    public ShopUser get(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found: "+id));
    }
    public ShopUser update(Long id, ShopUser updated) {
        ShopUser user=get(id);
        user.setName(updated.getName()); user.setEmail(updated.getEmail());
        user.setPhone(updated.getPhone()); user.setAddress(updated.getAddress());
        return repository.save(user);
    }
    public void delete(Long id) { repository.delete(get(id)); }
}
