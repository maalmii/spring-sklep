package com.mmiro.sklep.controllers;


import com.mmiro.sklep.entity.Product;
import com.mmiro.sklep.entity.User;
import com.mmiro.sklep.service.AdminService;

import com.mmiro.sklep.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    private final AdminService adminService;
    private final UserService userService;

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> softDeleteUser(@PathVariable String id) {
        adminService.softDeleteUser(id);
        return ResponseEntity.ok("User soft deleted");
    }

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return adminService.getAllProducts();
    }

    @PostMapping("/products/add")
    public ResponseEntity<String> addProduct(@RequestBody Product product) {
        try {
            adminService.addProduct(product);
            return ResponseEntity.ok("Product added");
        }catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/products/delete")
    public ResponseEntity<String> deleteProduct(@RequestBody Map<String, String> request) {
        try {
            String productId = request.get("productId");
            adminService.deleteProduct(productId);
            return ResponseEntity.ok("Product deleted");
        }catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @PutMapping("/users/{id}/role")
    public ResponseEntity<String> assignRole(@PathVariable String id, @RequestParam String roleName) {
        adminService.assignRole(id, roleName);
        return ResponseEntity.ok("Role assigned");
    }

    @PutMapping("/users/{id}/remove-role")
    public ResponseEntity<String> removeRole(@PathVariable String id, @RequestParam String role) {
        adminService.removeRole(id, role);
        return ResponseEntity.ok("Role removed");
    }

    @DeleteMapping("/users/{id}/basket")
    public ResponseEntity<String> clearUserBasket(@PathVariable String id) {
        try {
            adminService.clearUserBasket(id);
            return ResponseEntity.ok("User's basket cleared");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}
