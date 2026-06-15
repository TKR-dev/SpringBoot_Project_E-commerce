package com.employee.management.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.employee.management.dto.CartItemRequest;
import com.employee.management.model.CartItem;
import com.employee.management.model.Product;
import com.employee.management.model.Student;
import com.employee.management.repository.CartItemRepository;
import com.employee.management.repository.ProductRepository;
import com.employee.management.repository.StudentRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class CartService {
    private final ProductRepository productRepository;
    private final StudentRepository studentRepository;
    private final CartItemRepository cartItemRepository;

    public Boolean addToCart(String studentId, CartItemRequest cartItemRequest) {
        Optional<Product> productOpt = productRepository.findById(cartItemRequest.getProductId());

        if (productOpt.isEmpty()){
            return false;
        }
        Product product = productOpt.get();
        if(product.getStockQuantity() < cartItemRequest.getQuantity()) {
            return false;
        }

        Optional<Student> studentOpt = studentRepository.findById(Long.valueOf(studentId));
        if (studentOpt.isEmpty()) {
            return false;
        }
        Student student = studentOpt.get();
        CartItem existingCartItem = cartItemRepository.findByStudentAndProduct(student, product);
        if(existingCartItem != null) {
            existingCartItem.setQuantity(existingCartItem.getQuantity() + cartItemRequest.getQuantity());
            existingCartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(existingCartItem.getQuantity())));
            cartItemRepository.save(existingCartItem);
        } else {
            CartItem cartItem = new CartItem();
            cartItem.setStudent(student);
            cartItem.setProduct(product);
            cartItem.setQuantity(cartItemRequest.getQuantity());
            cartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity())));
            cartItemRepository.save(cartItem);
        }

        return true;

    }

    public boolean deleteItemFromCart(String studentId, Long productId) {
        Optional<Product> productOpt = productRepository.findById(productId);
        Optional<Student> studentOpt = studentRepository.findById(Long.valueOf(studentId));
        if(productOpt.isPresent() && studentOpt.isPresent()){
            cartItemRepository.deleteByStudentIdAndProductId(studentOpt.get(),productOpt.get());
            return true;
        }
        return false;
    }

    public List<CartItem> getCart(String studentId) {
        return studentRepository.findById(Long.valueOf(studentId)).map(cartItemRepository::findByStudent).orElseGet(List::of);
    }


}