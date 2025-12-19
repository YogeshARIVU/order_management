package com.example.demo.service;

import com.example.demo.entity.Order;
import com.example.demo.repo.OrderRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepo repo;

    public OrderService(OrderRepo repo) {
        this.repo = repo;
    }

    public Order create(Order order) {
        order.setStatus("PLACED");
        order.setCreatedAt(LocalDateTime.now());
        return repo.save(order);
    }

    public Order updateStatus(Long id, String status) {
        Order o = repo.findById(id).orElseThrow();
        o.setStatus(status);
        return repo.save(o);
    }

    public List<Order> getAll() {
        return repo.findAll();
    }
}


