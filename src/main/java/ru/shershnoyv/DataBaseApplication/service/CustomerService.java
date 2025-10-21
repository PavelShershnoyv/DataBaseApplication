package ru.shershnoyv.DataBaseApplication.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.shershnoyv.DataBaseApplication.entity.Customer;
import ru.shershnoyv.DataBaseApplication.repository.CustomerRepository;
import ru.shershnoyv.DataBaseApplication.repository.OrderRepository;

import java.util.List;

@Service
@Transactional
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;

    public CustomerService(CustomerRepository customerRepository, OrderRepository orderRepository) {
        this.customerRepository = customerRepository;
        this.orderRepository = orderRepository;
    }

    public Customer create(String name, String email) {
        Customer c = new Customer();
        c.setName(name);
        c.setEmail(email);
        return customerRepository.save(c);
    }

    public Customer update(Long id, String name, String email) {
        Customer c = customerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found: " + id));
        if (name != null) c.setName(name);
        if (email != null) c.setEmail(email);
        return customerRepository.save(c);
    }

    public void delete(Long id) {
        customerRepository.deleteById(id);
    }

    public Customer get(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found: " + id));
    }

    public List<Customer> list() {
        return customerRepository.findAll();
    }
}