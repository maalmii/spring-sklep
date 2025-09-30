package com.mmiro.sklep.controllers;

import com.mmiro.sklep.entity.BasketItem;
import com.mmiro.sklep.entity.Payment;
import com.mmiro.sklep.entity.Product;
import com.mmiro.sklep.service.impl.UserServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("/user")
public class UserController {
    private final UserServiceImpl userService;

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return userService.getAllProducts();
    }

    @GetMapping("/basket")
    public List<BasketItem> getBasket(Authentication authentication) {
            String login = authentication.getName();
            return userService.getBasket(login);
    }


    @PostMapping("/basket/add")
    public ResponseEntity<String> addBasket(@RequestBody Map<String, String> productId, Authentication authentication) {
        try {
            String login = authentication.getName();
            String id = productId.get("productId");
            userService.addProductToBasket(login, id);
            return ResponseEntity.ok("Added");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @DeleteMapping("/basket/delete")
    public ResponseEntity<String> deleteBasket(@RequestBody Map<String, String> productId, Authentication authentication) {
        try {
            String login = authentication.getName();
            String id = productId.get("productId");
            userService.deleteProductFromBasket(login, id);
            return ResponseEntity.ok("Deleted");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/payments")
    public ResponseEntity<List<Payment>> getUserPayments(Authentication authentication) {
        String login = authentication.getName();
        List<Payment> payments = userService.getPaymentsForUser(login);
        return ResponseEntity.ok(payments);
    }


}
