package ru.shershnoyv.DataBaseApplication.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.shershnoyv.DataBaseApplication.entity.Category;
import ru.shershnoyv.DataBaseApplication.entity.Product;
import ru.shershnoyv.DataBaseApplication.repository.CategoryRepository;
import ru.shershnoyv.DataBaseApplication.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public Product create(String name, BigDecimal price, int stock, Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new IllegalArgumentException("Category not found: " + categoryId));
        Product p = new Product();
        p.setName(name);
        p.setPrice(price);
        p.setStock(stock);
        p.setCategory(category);
        return productRepository.save(p);
    }

    public Product update(Long id, String name, BigDecimal price, int stock, Long categoryId) {
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + id));
        if (name != null) p.setName(name);
        if (price != null) p.setPrice(price);
        p.setStock(stock);
        if (categoryId != null) {
            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new IllegalArgumentException("Category not found: " + categoryId));
            p.setCategory(category);
        }
        return productRepository.save(p);
    }

    public void delete(Long id) {
        productRepository.deleteById(id);
    }

    public Product get(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + id));
    }

    public List<Product> listByCategory(Long categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }

    public void reduceStock(Long productId, int qty) {
        Product p = get(productId);
        int newStock = p.getStock() - qty;
        if (newStock < 0) throw new IllegalStateException("Insufficient stock for product: " + productId);
        p.setStock(newStock);
        productRepository.save(p);
    }

    public List<Product> findLowStock(int threshold) {
        return productRepository.findByStockLessThan(threshold);
    }

    public List<Product> search(String query) {
        return productRepository.searchByName(query);
    }
}