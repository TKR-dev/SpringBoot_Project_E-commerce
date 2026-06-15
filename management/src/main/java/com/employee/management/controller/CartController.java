package com.employee.management.controller;


import com.employee.management.dto.CartItemRequest;
import com.employee.management.model.CartItem;
import com.employee.management.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor // to reduce boiler plate code
    @RequestMapping("/api/cart")
public class CartController {
    private final CartService cartService;


    @PostMapping
    public ResponseEntity<String> addToCart(
            @RequestHeader("x-Student-ID") String studentId, // associate the cart with the student the requestheader thing is used!
            @RequestBody CartItemRequest request){
        if(!cartService.addToCart(studentId,request)){
            return ResponseEntity.badRequest().body("Product is Out of Stock or User not Found");
        }
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/item/{productId}")
    public ResponseEntity<Void> removeFromCart(
            @RequestHeader ("X-Student-ID") String studentId,
            @PathVariable Long productId){
        boolean deleted = cartService.deleteItemFromCart(studentId,productId);
        return deleted? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping()
    public ResponseEntity<List<CartItem>> getCart(@RequestHeader("x-Student-ID") String studentId){
        return ResponseEntity.ok(cartService.getCart(studentId));
    }


}
