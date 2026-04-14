package com.example.jsonview.Service;

import com.example.jsonview.Model.Order;
import com.example.jsonview.Model.User;
import com.example.jsonview.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;

    public User getUser(long id) {
        return userRepository.findById(id).orElseThrow(NoSuchElementException::new);
    }
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    public User createUser(User user) {
        return userRepository.save(user);
    }
    public User updateUser(User user, long id) {
        Optional<User> fromDB = userRepository.findById(id);
        if(fromDB.isEmpty()) throw new NoSuchElementException();
        else {
            if(!user.getName().isEmpty()) {
               fromDB.get().setName(user.getName());
            }
            if(!user.getEmail().isEmpty()) {
                fromDB.get().setEmail(user.getEmail());
            }
            if(!user.getOrders().isEmpty()) {
                for(Order o : user.getOrders()) {
                    fromDB.get().setOrder(o);
                }
            }
        }
        userRepository.save(fromDB.get());
        return fromDB.get();
    }
    public void deleteUser(long id) {
        if(userRepository.existsById(id)) {
            userRepository.deleteById(id);
        }
        else throw new NoSuchElementException();
    }
}
