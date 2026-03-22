package org.example.cart_managment.controller;

import org.example.cart_managment.entity.CartItem;
import org.example.cart_managment.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    //CREATE
    @PostMapping("/add")
    public ResponseEntity<CartItem> addItemToCart(@RequestBody CartItem cartItem) {
        return ResponseEntity.ok(cartService.addToCart(cartItem));
    }

    //Read ALL
    @GetMapping("/items")
    public ResponseEntity<List<CartItem>> getAllCartItems() {
        return ResponseEntity.ok(cartService.getCartItems());
    }

    //SEARCH
    @GetMapping("/search")
    public ResponseEntity<List<CartItem>> searchItemByName(@RequestParam String name) {
        return ResponseEntity.ok(cartService.searchItemByName(name));
    }

    //UPDATE
    @PutMapping("/edit/{id}")
    public ResponseEntity<CartItem> updateCartItem(
            @PathVariable Integer id,
            @RequestBody CartItem cartItem) {

        CartItem updatedItem = cartService.editCartItem(id, cartItem).orElseThrow(() -> new RuntimeException("Item not found"));
        return ResponseEntity.ok(updatedItem);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCartItem(@PathVariable Integer id) {
        cartService.deleteCartItem(id);
        return ResponseEntity.ok("Item deleted successfully");
    }

}
