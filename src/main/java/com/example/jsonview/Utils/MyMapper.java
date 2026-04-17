package com.example.jsonview.Utils;

import com.example.jsonview.Controller.OrderDTO;
import com.example.jsonview.Controller.UserDTO;
import com.example.jsonview.Model.Order;
import com.example.jsonview.Model.User;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MyMapper {
    UserDTO userToUserDTO(User user);
    User userDTOtoUser(UserDTO userDTO);
    List<UserDTO> usersToUsersDTO(List<User> users);
    @Mapping(target = "user_id",expression = "java(order.getUser().getId())")
    OrderDTO orderToOrderDTO(Order order);
    Order orderDTOToOrder(OrderDTO orderDTO);
    List<OrderDTO> ordersToOrdersDTO(List<Order> orders);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateUserFromDTO(UserDTO dto, @MappingTarget User user);

}
