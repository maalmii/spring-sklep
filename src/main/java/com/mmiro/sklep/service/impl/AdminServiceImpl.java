package com.mmiro.sklep.service.impl;

import com.mmiro.sklep.entity.BasketItem;
import com.mmiro.sklep.entity.Product;
import com.mmiro.sklep.entity.Role;
import com.mmiro.sklep.entity.User;
import com.mmiro.sklep.repos.BasketItemRepository;
import com.mmiro.sklep.repos.ProductRepository;
import com.mmiro.sklep.repos.RoleRepository;
import com.mmiro.sklep.repos.UserRepository;
import com.mmiro.sklep.service.AdminService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;


@Service
@AllArgsConstructor
public class AdminServiceImpl implements AdminService {
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BasketItemRepository basketItemRepository;

    @Override
    public void addProduct(Product productNew) {
        Product product = Product.builder()
                .id(UUID.randomUUID().toString())
                .name(productNew.getName())
                .price(productNew.getPrice())
                .build();
        productRepository.save(product);
    }

    @Override
    public void deleteProduct(String productId) {
        productRepository.deleteById(productId);
    }


    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }


    @Override
    public void softDeleteUser(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.isEnabled()) {
            throw new RuntimeException("User already deleted");
        }

        user.setEnabled(false);
        userRepository.save(user);
    }

    @Override
    public void assignRole(String id, String roleName) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        user.getRoles().clear();
        user.getRoles().add(role);
        userRepository.save(user);
    }


    @Override
    public void removeRole(String id, String roleName) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        boolean removed = user.getRoles().removeIf(r -> r.getName().equals(roleName));

        if (removed) {
            userRepository.save(user);
        }
    }

    @Override
    @Transactional
    public void clearUserBasket(String userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<BasketItem> basket = user.getBasket();

        basketItemRepository.deleteAll(basket);

        basket.clear();

        userRepository.save(user);
    }
}
