package com.example.jsonview.Utils;
import com.example.jsonview.Model.Order;
import com.example.jsonview.Model.User;
import com.example.jsonview.Repository.OrderRepository;
import com.example.jsonview.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataLoader implements CommandLineRunner {
    @Autowired
    OrderRepository orderRepository;
    @Autowired
    UserRepository userRepository;


    @Override
    public void run(String... args) throws Exception {
        for(int i = 0;i<100;i++) {
            User u = User.builder()
                    .name(String.format("User number %d",i))
                    .email(String.format("%d@aa.net",i))
                    .build();
            u.addOrder(Order.builder()
                    .productName(String.format("Order number %d",i))
                    .amount(BigDecimal.valueOf(i*101+10.50))
                    .status(Order.Status.CREATED)
                    .build());
            u.addOrder(Order.builder()
                    .productName(String.format("Order number %d",i+1))
                    .amount(BigDecimal.valueOf(i*102+10.50))
                    .status(Order.Status.CREATED)
                    .build());
            userRepository.save(u);
        }
    }
}