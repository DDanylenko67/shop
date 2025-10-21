package dev.ddanylenko.dev_shop.order.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@ToString
@Table(name = "orders")
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false)
    private String phoneNumber;

    @Column(nullable = false)
    private LocalDateTime dateOfCreate;

    private LocalDateTime dateOfStatusUpdate;

    @Column(nullable = false)
    private String oblast;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String fullName;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;
}
