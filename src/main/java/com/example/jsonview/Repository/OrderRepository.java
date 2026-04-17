package com.example.jsonview.Repository;

import com.example.jsonview.Model.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.ListPagingAndSortingRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface OrderRepository extends ListPagingAndSortingRepository<Order,Long>,ListCrudRepository<Order,Long> {
    public Page<Order> getOrdersByUserId(long id, Pageable pageable);
}
