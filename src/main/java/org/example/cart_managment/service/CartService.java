package org.example.cart_managment.service;

import org.example.cart_managment.entity.CartItem;
import org.example.cart_managment.repository.CartRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CartService {
    private final CartRepository cartRepository;

    public CartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    //CREATE
    public CartItem addToCart(CartItem cartItem) {
        return cartRepository.save(cartItem);
    }

    //READ ALL
    public List<CartItem> getCartItems() {
        return cartRepository.findAll();
    }

    //READ SEARCH

    public List<CartItem> searchItemByName(String name) {
        return cartRepository.findByNameContainingIgnoreCase(name);
    }

    //UPDATE
    public Optional<CartItem> editCartItem(Integer id, CartItem updateItem) {
        return cartRepository.findById(id).map(item -> {
            item.setName(updateItem.getName());
            item.setPrice(updateItem.getPrice());
            item.setQuantity(updateItem.getQuantity());
            return cartRepository.save(item);
        });
    }

    //DELETE
    public boolean deleteCartItem(Integer id) {
        if (cartRepository.existsById(id)) {
            cartRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
