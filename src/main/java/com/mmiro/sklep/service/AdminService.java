package com.mmiro.sklep.service;

import com.mmiro.sklep.entity.Product;

import java.util.List;

public interface AdminService {
    void addProduct(Product productNew);

    void deleteProduct(String productId);


    List<Product> getAllProducts();

    void softDeleteUser(String id);

    void assignRole(String id, String roleName);

    void removeRole(String id, String roleName);

    void clearUserBasket(String userId);
}
