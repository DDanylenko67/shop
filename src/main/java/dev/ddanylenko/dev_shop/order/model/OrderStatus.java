package dev.ddanylenko.dev_shop.order.model;

import lombok.ToString;

@ToString
public enum OrderStatus {
    CREATED,
    PROCESSING,
    PACKING,
    DELIVERED,
    CANCELLED,
}
