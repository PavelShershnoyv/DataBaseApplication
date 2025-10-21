package ru.shershnoyv.DataBaseApplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.shershnoyv.DataBaseApplication.entity.Category;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    Optional<Category> findByName(String name);
}