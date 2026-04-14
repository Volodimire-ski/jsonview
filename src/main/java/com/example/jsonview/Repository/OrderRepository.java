package com.example.jsonview.Repository;

import com.example.jsonview.Model.Order;
import org.springframework.data.repository.ListCrudRepository;

public interface OrderRepository extends ListCrudRepository<Order,Long> {
}
