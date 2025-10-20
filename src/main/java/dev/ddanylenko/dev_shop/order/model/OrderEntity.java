package dev.ddanylenko.dev_shop.order.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "orders")
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public long id;

    @Column(nullable = false)
    private String phoneNumber;

    @Column(nullable = false)
    private String oblast;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String fullName;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;
}
