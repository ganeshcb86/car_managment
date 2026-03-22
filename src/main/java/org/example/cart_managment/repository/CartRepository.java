package org.example.cart_managment.repository;

import org.example.cart_managment.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartRepository extends JpaRepository<CartItem, Integer> {
    List<CartItem> findByNameContainingIgnoreCase(String name);
}
