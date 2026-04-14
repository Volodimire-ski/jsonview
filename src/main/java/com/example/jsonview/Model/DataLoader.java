package com.example.jsonview.Model;
import com.example.jsonview.Repository.OrderRepository;
import com.example.jsonview.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {
    @Autowired
    UserRepository userRepository;
    @Autowired
    OrderRepository orderRepository;

    @Override
    public void run(String... args) throws Exception {
        User us1 = new User("Ivan","as@mail.ru");
        User us2 = new User("Petya","petya@ya.ru");
        Order a = new Order("Phone", BigDecimal.valueOf(30000.50), Order.OrderStatus.CREATED);
        Order b = new Order("Laptop", BigDecimal.valueOf(50400.10), Order.OrderStatus.CREATED);
        Order c = new Order("PC", BigDecimal.valueOf(71000.25), Order.OrderStatus.IN_PROGRESS);
        Order d = new Order("Car", BigDecimal.valueOf(370000.50), Order.OrderStatus.CONFIRMED);
        Order e = new Order("Home", BigDecimal.valueOf(5000000.50), Order.OrderStatus.CREATED);
        us1.setOrder(a);
        us1.setOrder(b);
        us2.setOrder(c);
        us2.setOrder(d);
        us2.setOrder(e);
        userRepository.saveAll(List.of(us1,us2));
    }
}




//static class A {
//    static { System.out.print("A"); }
//
//    { System.out.print("B"); }
//
//    public A() { System.out.print("C"); }
//}
//static class B extends A {
//    static { System.out.print("D"); }
//
//    { System.out.print("E"); }
//
//    public B() { System.out.print("F"); }
//}
//public static void main(String[] args) {
//    new B();
//}