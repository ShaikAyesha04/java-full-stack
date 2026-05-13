package com.transport.demo.controller;

import com.transport.demo.model.Order;
import com.transport.demo.repository.OrderRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
@CrossOrigin
public class CustomerController {

    @Autowired
    private OrderRepository orderRepository;

    // 🔥 Get orders for customer
    @GetMapping("/orders/{customerId}")
    public List<Order> getCustomerOrders(@PathVariable Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }
}