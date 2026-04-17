package com.example.jsonview.Model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.math.BigDecimal;

@Entity(name = "orders")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private User user;

    @NotBlank
    private String productName;

    private BigDecimal amount;

    private Status status;

    public enum Status {
        CREATED,
        IN_PROGRESS,
        CONFIRMED
    }
}
