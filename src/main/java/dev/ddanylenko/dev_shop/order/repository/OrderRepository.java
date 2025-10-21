package dev.ddanylenko.dev_shop.order.repository;

import dev.ddanylenko.dev_shop.order.model.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
}
