package com.example.jsonview.Service;

import com.example.jsonview.Controller.UserDTO;
import com.example.jsonview.Model.User;
import com.example.jsonview.Repository.OrderRepository;
import com.example.jsonview.Repository.UserRepository;
import com.example.jsonview.Utils.MyMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.NoSuchElementException;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final MyMapper mapper;

    @Autowired
    public UserService(UserRepository userRepository, OrderRepository orderRepository, MyMapper mapper) {
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
        this.mapper = mapper;
    }

    public UserDTO getUser(long id) {
        User user = userRepository.findById(id).orElseThrow(NoSuchElementException::new);
        return mapper.userToUserDTO(user);
    }
    public Page<UserDTO> getAllUsers(Pageable pageable) {
        Page<User> users = userRepository.findAll(pageable);
        return users.map(mapper::userToUserDTO);
    }
    public UserDTO createUser(UserDTO userDTO) {
        User user = mapper.userDTOtoUser(userDTO);
        return mapper.userToUserDTO(userRepository.save(user));
    }
    public UserDTO updateUser(UserDTO dto, long id) {
        User user = userRepository.findById(id).orElseThrow(NoSuchElementException::new);
        mapper.updateUserFromDTO(dto,user);
        return mapper.userToUserDTO(userRepository.save(user));
    }
    public void deleteUser(long id) {
        if(userRepository.existsById(id)) {
            userRepository.deleteById(id);
        }
        else throw new NoSuchElementException();
    }
}
