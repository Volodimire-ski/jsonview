package com.example.jsonview;

import com.example.jsonview.Controller.OrderDTO;
import com.example.jsonview.Controller.UserController;
import com.example.jsonview.Controller.UserDTO;
import com.example.jsonview.Service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.hamcrest.Matchers.*;

@WebMvcTest(UserController.class)
public class UserControllerTest {
    private final List<UserDTO> users = new ArrayList<>();
    private final Page<UserDTO> page = new PageImpl<>(users);

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    UserService userService;

    @BeforeEach
    public void init(){
        for(int i = 0;i<10;i++) {
            users.add(UserDTO.builder()
                    .name(String.format("User number %d",i))
                    .email(String.format("%d@mail.com",i))
                    .orders(List.of(new OrderDTO()))
                    .build());

        }
    }

    @Test
    void giveUserReturnUser() throws Exception{
        when(userService.getUser(5)).thenReturn(users.get(5));
        mockMvc.perform(get("/api/users/5"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("User number 5")))
                .andExpect(jsonPath("$.email", is("5@mail.com")))
                .andExpect(jsonPath("$.orders").exists());
    }
    @Test
    void giveAllUsersReturnAllUsers() throws Exception {
        when(userService.getAllUsers(page.getPageable())).thenReturn(page);
        mockMvc.perform(get("/api/users"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.orders").doesNotExist());
    }
}
