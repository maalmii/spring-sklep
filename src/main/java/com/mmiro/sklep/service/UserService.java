package com.mmiro.sklep.service;

import com.mmiro.sklep.entity.BasketItem;
import com.mmiro.sklep.entity.Payment;
import com.mmiro.sklep.entity.Product;
import com.mmiro.sklep.entity.User;
import com.mmiro.sklep.request.LoginRequest;

import java.util.List;

public interface UserService {

    public void deleteProductFromBasket(String login, String productId);
    public List<BasketItem> getBasket(String login);


    void addProductToBasket(String login, String productId);

    void register(LoginRequest req);

    List<User> getAllUsers();


    List<Product> getAllProducts();

    List<Payment> getPaymentsForUser(String login);
}
