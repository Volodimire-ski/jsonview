package com.example.jsonview;


import com.example.jsonview.Controller.UserController;
import com.example.jsonview.Model.User;
import com.example.jsonview.Service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

@WebMvcTest(UserController.class)
public class UserControllerTest {
    List<User> users = new ArrayList<>();
    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    UserService userService;

    @BeforeEach
    public void init(){
        for(int i = 0;i<10;i++) {
            users.add(new User("User + ".concat(String.valueOf(i)),"a@aa.aa"));
        }
    }

    @Test
    void giveUserReturnUser() throws Exception{
        when(userService.getUser(5)).thenReturn(users.get(5));
        mockMvc.perform(get("/api/users/5"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("User + 5")))
                .andExpect(jsonPath("$.email", is("a@aa.aa")))
                .andExpect(jsonPath("$.orders").exists());
    }
    @Test
    void giveAllUsersReturnAllUsers() throws Exception {
        when(userService.getAllUsers()).thenReturn(users);
        mockMvc.perform(get("/api/users"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.orders").doesNotExist());
    }
}
