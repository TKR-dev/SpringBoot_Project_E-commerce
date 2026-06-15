package com.employee.management.service;

import com.employee.management.dto.OrderResponse;
import com.employee.management.model.CartItem;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final CartService cartService;
    private final StudentService studentService;
    public Optional<OrderResponse> createOrder(String studentId) {
        // validate the cart
        List<CartItem> cartItems = cartService.getCart(studentId);
        if(cartItems.isEmpty()){
            
        }
    }
}
