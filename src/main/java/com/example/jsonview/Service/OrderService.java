package com.example.jsonview.Service;

import com.example.jsonview.Controller.OrderDTO;
import com.example.jsonview.Model.Order;
import com.example.jsonview.Repository.OrderRepository;
import com.example.jsonview.Utils.MyMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.NoSuchElementException;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final MyMapper mapper;

    @Autowired
    public OrderService(OrderRepository orderRepository, MyMapper mapper) {
        this.orderRepository = orderRepository;
        this.mapper = mapper;
    }

    public OrderDTO findById(long id) {
        Order order = orderRepository.findById(id).orElseThrow(NoSuchElementException::new);
        return mapper.orderToOrderDTO(order);
    }
    public Page<OrderDTO> getAllOrders(Pageable pageable) {
        Page<Order> orders = orderRepository.findAll(pageable);
        return orders.map(mapper::orderToOrderDTO);
    }
}
