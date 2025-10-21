package ru.shershnoyv.DataBaseApplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.shershnoyv.DataBaseApplication.entity.Order;

import java.math.BigDecimal;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByCustomerId(Long customerId);

    @Query("SELECT o.customer.id, SUM(o.total) FROM Order o GROUP BY o.customer.id ORDER BY SUM(o.total) DESC")
    List<Object[]> topCustomersBySpend();

    @Query("SELECT COALESCE(SUM(o.total), 0) FROM Order o WHERE o.customer.id = :customerId")
    BigDecimal totalSpendByCustomer(@Param("customerId") Long customerId);
}