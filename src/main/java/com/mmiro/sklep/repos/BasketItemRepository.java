package com.mmiro.sklep.repos;

import com.mmiro.sklep.entity.BasketItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BasketItemRepository extends JpaRepository<BasketItem, String> {
}

