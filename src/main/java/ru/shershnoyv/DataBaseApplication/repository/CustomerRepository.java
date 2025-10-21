package ru.shershnoyv.DataBaseApplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.shershnoyv.DataBaseApplication.entity.Customer;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByEmail(String email);
}