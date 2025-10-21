package ru.shershnoyv.DataBaseApplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.shershnoyv.DataBaseApplication.entity.OrderItem;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    List<OrderItem> findByOrderId(Long orderId);
}