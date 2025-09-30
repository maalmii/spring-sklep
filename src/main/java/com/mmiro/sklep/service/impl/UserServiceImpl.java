package com.mmiro.sklep.service.impl;

import com.mmiro.sklep.entity.*;
import com.mmiro.sklep.repos.BasketItemRepository;
import com.mmiro.sklep.repos.ProductRepository;
import com.mmiro.sklep.repos.RoleRepository;
import com.mmiro.sklep.repos.UserRepository;
import com.mmiro.sklep.request.LoginRequest;
import com.mmiro.sklep.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    @Autowired
    private BasketItemRepository basketItemRepository;


    @Override
    @Transactional
    public void deleteProductFromBasket(String login, String productId) {
        User user = userRepository
                .findByLogin(login)
                .orElseThrow(() -> new RuntimeException("User not found"));

        BasketItem itemToRemove = user.getBasket().stream()
                .filter(p -> p.getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Basket item not found"));


        user.getBasket().remove(itemToRemove);
        basketItemRepository.delete(itemToRemove);
    }

    @Override
    public List<BasketItem> getBasket(String login) {

        return userRepository.findByLogin(login).orElseThrow().getBasket();
    }



    @Override
    public void addProductToBasket(String login, String productId) {
        User user = userRepository
                .findByLogin(login)
                .orElseThrow();
        Product product = productRepository
                .findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        BasketItem item = BasketItem.builder()
                .user(user)
                .product(product)
                .build();

        basketItemRepository.save(item);
    }

    @Override
    public void register(LoginRequest req) {
        if (userRepository.findByLogin(req.getLogin()).isPresent()) {
            throw new IllegalArgumentException("User with such login already exists.");
        }

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new IllegalStateException("ROLE_USER not found."));

        User user = User.builder()
                .id(UUID.randomUUID().toString())
                .login(req.getLogin())
                .password(passwordEncoder.encode(req.getPassword()))
                .roles(Set.of(userRole))
                .enabled(true)
                .basket(new ArrayList<>())
                .build();

        userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public List<Payment> getPaymentsForUser(String login) {
        User user = userRepository.findByLogin(login)
                .orElseThrow(() -> new EntityNotFoundException("User not found with login: " + login));
        return user.getPayment();
    }
}

