package com.example.jsonview.Controller;

import com.example.jsonview.Model.Order;
import com.example.jsonview.Service.OrderService;
import com.fasterxml.jackson.annotation.JsonView;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Validated
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/{id}")
    @JsonView(View.Internal.class)
    public Order getOrder(@PathVariable @Min(0) long id) {
        return orderService.findById(id);
    }

    @GetMapping
    @JsonView(View.Internal.class)
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

}
