package com.example.jsonview.Controller;

import com.example.jsonview.Model.Order;
import com.fasterxml.jackson.annotation.JsonView;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {
    @JsonView(View.Public.class)
    private Long id;
    @JsonView(View.Internal.class)
    private long user_id;
    @JsonView(View.Public.class)
    private String productName;
    @JsonView(View.Public.class)
    private BigDecimal amount;
    @JsonView(View.Internal.class)
    private Order.Status status;
}
