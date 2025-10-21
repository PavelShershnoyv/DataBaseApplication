package ru.shershnoyv.DataBaseApplication.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.shershnoyv.DataBaseApplication.entity.Customer;
import ru.shershnoyv.DataBaseApplication.entity.Order;
import ru.shershnoyv.DataBaseApplication.entity.OrderItem;
import ru.shershnoyv.DataBaseApplication.entity.Product;
import ru.shershnoyv.DataBaseApplication.repository.CustomerRepository;
import ru.shershnoyv.DataBaseApplication.repository.OrderItemRepository;
import ru.shershnoyv.DataBaseApplication.repository.OrderRepository;
import ru.shershnoyv.DataBaseApplication.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.*;

@Service
@Transactional
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, OrderItemRepository orderItemRepository,
                        CustomerRepository customerRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }

    public Order get(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));
    }

    public List<Order> listByCustomer(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public void delete(Long id) {
        orderRepository.deleteById(id);
    }

    public Order placeOrder(Long customerId, Map<Long, Integer> productQtyMap) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found: " + customerId));

        Order order = new Order();
        order.setCustomer(customer);
        order.setStatus("NEW");
        order = orderRepository.save(order);

        BigDecimal total = BigDecimal.ZERO;

        for (Map.Entry<Long, Integer> entry : productQtyMap.entrySet()) {
            Long productId = entry.getKey();
            int qty = entry.getValue();

            Product product = productRepository.findById(productId)
                    .orElseThrow(() -> new IllegalArgumentException("Product not found: " + productId));
            if (product.getStock() < qty) {
                throw new IllegalStateException("Insufficient stock for product: " + productId);
            }
            product.setStock(product.getStock() - qty);
            productRepository.save(product);

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(qty);
            item.setUnitPrice(product.getPrice());
            item.setSubtotal(product.getPrice().multiply(BigDecimal.valueOf(qty)));
            orderItemRepository.save(item);
            total = total.add(item.getSubtotal());
            order.getItems().add(item);
        }

        order.setTotal(total);
        order.setStatus("PLACED");
        return orderRepository.save(order);
    }

    public Order cancelOrder(Long orderId) {
        Order order = get(orderId);
        if (Objects.equals(order.getStatus(), "CANCELLED")) return order;

        for (OrderItem item : order.getItems()) {
            Product p = item.getProduct();
            p.setStock(p.getStock() + item.getQuantity());
            productRepository.save(p);
        }
        order.setStatus("CANCELLED");
        return orderRepository.save(order);
    }

    public BigDecimal totalSpendByCustomer(Long customerId) {
        return orderRepository.totalSpendByCustomer(customerId);
    }

    public List<Long> topCustomersBySpendIds() {
        List<Object[]> rows = orderRepository.topCustomersBySpend();
        List<Long> ids = new ArrayList<>();
        for (Object[] row : rows) {
            ids.add((Long) row[0]);
        }
        return ids;
    }
}