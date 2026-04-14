package com.example.jsonview.Service;

import com.example.jsonview.Model.Order;
import com.example.jsonview.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class OrderService {
    @Autowired
    OrderRepository orderRepository;

    public Order findById(long id) {
            return orderRepository.findById(id).orElseThrow(NoSuchElementException::new);
    }
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
