package ru.shershnoyv.DataBaseApplication.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.shershnoyv.DataBaseApplication.dto.PlaceOrderRequest;
import ru.shershnoyv.DataBaseApplication.entity.Order;
import ru.shershnoyv.DataBaseApplication.service.OrderService;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Tag(name = "Orders")
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/{id}")
    @Operation(summary = "Get order by id")
    public ResponseEntity<Order> get(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.get(id));
    }

    @GetMapping("/by-customer/{customerId}")
    @Operation(summary = "List orders for customer")
    public ResponseEntity<List<Order>> listByCustomer(@PathVariable Long customerId) {
        return ResponseEntity.ok(orderService.listByCustomer(customerId));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete order")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        orderService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/place")
    @Operation(summary = "Place order")
    public ResponseEntity<Order> placeOrder(@RequestBody PlaceOrderRequest req) {
        Map<Long, Integer> productQtyMap = new HashMap<>();
        if (req.getItems() != null) {
            for (PlaceOrderRequest.Item item : req.getItems()) {
                productQtyMap.put(item.getProductId(), item.getQuantity());
            }
        }
        Order order = orderService.placeOrder(req.getCustomerId(), productQtyMap);
        return ResponseEntity.ok(order);
    }

    @PostMapping("/{id}/cancel")
    @Operation(summary = "Cancel order")
    public ResponseEntity<Order> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.cancelOrder(id));
    }

    @GetMapping("/total-spend/{customerId}")
    @Operation(summary = "Total spend for customer")
    public ResponseEntity<BigDecimal> totalSpend(@PathVariable Long customerId) {
        return ResponseEntity.ok(orderService.totalSpendByCustomer(customerId));
    }

    @GetMapping("/top-customers")
    @Operation(summary = "Top customers by spend (IDs)")
    public ResponseEntity<List<Long>> topCustomers() {
        return ResponseEntity.ok(orderService.topCustomersBySpendIds());
    }
}