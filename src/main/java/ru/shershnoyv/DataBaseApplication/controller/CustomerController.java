package ru.shershnoyv.DataBaseApplication.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.shershnoyv.DataBaseApplication.dto.CustomerRequest;
import ru.shershnoyv.DataBaseApplication.entity.Customer;
import ru.shershnoyv.DataBaseApplication.service.CustomerService;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@Tag(name = "Customers")
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    @Operation(summary = "Create customer")
    public ResponseEntity<Customer> create(@RequestBody CustomerRequest req) {
        Customer c = customerService.create(req.getName(), req.getEmail());
        return ResponseEntity.ok(c);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update customer")
    public ResponseEntity<Customer> update(@PathVariable Long id, @RequestBody CustomerRequest req) {
        Customer c = customerService.update(id, req.getName(), req.getEmail());
        return ResponseEntity.ok(c);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete customer")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        customerService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get customer by id")
    public ResponseEntity<Customer> get(@PathVariable Long id) {
        return ResponseEntity.ok(customerService.get(id));
    }

    @GetMapping
    @Operation(summary = "List customers")
    public ResponseEntity<List<Customer>> list() {
        return ResponseEntity.ok(customerService.list());
    }
}