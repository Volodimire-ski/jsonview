package com.example.jsonview.Controller;

import com.fasterxml.jackson.annotation.JsonView;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    @JsonView(View.Public.class)
    private Long id;
    @JsonView(View.Public.class)
    private String name;
    @JsonView(View.Public.class)
    private String email;
    @JsonView(View.Internal.class)
    private List<OrderDTO> orders;
}
