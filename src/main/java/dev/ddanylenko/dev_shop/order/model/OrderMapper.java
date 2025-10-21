package dev.ddanylenko.dev_shop.order.model;

public class OrderMapper {

    public static OrderEntity OrderDtoToOrderEntity(OrderDto orderDto) {
        return new OrderEntity(orderDto.getId(), orderDto.getPhoneNumber(), orderDto.getDateOfCreate(), orderDto.getDateOfStatusUpdate(),
                orderDto.getOblast(), orderDto.getCity(), orderDto.getFullName(), orderDto.getStatus());
    }

    public static OrderDto OrderEntityToOrderDto(OrderEntity orderEntity) {
        return new OrderDto(orderEntity.getId(), orderEntity.getPhoneNumber(), orderEntity.getDateOfCreate(), orderEntity.getDateOfStatusUpdate(),
                orderEntity.getOblast(), orderEntity.getCity(), orderEntity.getFullName(), orderEntity.getStatus());
    }
}
