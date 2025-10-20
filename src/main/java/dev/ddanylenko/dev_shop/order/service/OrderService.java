package dev.ddanylenko.dev_shop.order.service;

import dev.ddanylenko.dev_shop.category.model.CategoryEntity;
import dev.ddanylenko.dev_shop.order.model.OrderDto;
import dev.ddanylenko.dev_shop.order.model.OrderEntity;
import dev.ddanylenko.dev_shop.order.model.OrderMapper;
import dev.ddanylenko.dev_shop.order.repository.OrderRepository;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    private final Logger logger = LoggerFactory.getLogger(OrderService.class);

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<OrderEntity> getAll() {
        logger.info("Getting all orders");
        return orderRepository.findAll();
    }

    public OrderEntity getOrderById(long id) {
        logger.info("Getting order by id {}", id);
        return findById(id);
    }

    public OrderEntity createNewOrder(OrderDto orderDto) {
        logger.info("Creating new order {}", orderDto);
        if(orderDto.getId() != null){
            throw new IllegalArgumentException("Order id should be null");
        }
        OrderEntity orderEntity = OrderMapper.OrderDtoToOrderEntity(orderDto);
        return orderRepository.save(orderEntity);
    }

    public OrderEntity updateOrder(OrderDto orderDto) {
        logger.info("Updating order {}", orderDto);
        OrderEntity orderEntity = findById(orderDto.getId());
        orderEntity.setOblast(orderDto.getOblast());
        orderEntity.setCity(orderDto.getCity());
        orderEntity.setStatus(orderDto.getStatus());
        orderEntity.setFullName(orderDto.getFullName());
        orderEntity.setDateOfStatusUpdate(orderDto.getDateOfStatusUpdate());
        orderEntity.setDateOfCreate(orderDto.getDateOfCreate());
        orderEntity.setPhoneNumber(orderDto.getPhoneNumber());
        return orderRepository.save(orderEntity);
    }


    public OrderEntity findById(long id){
        return orderRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Wasn't founded order with id: " + id));
    }
}
