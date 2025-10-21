package ru.shershnoyv.DataBaseApplication.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.shershnoyv.DataBaseApplication.dto.ProductRequest;
import ru.shershnoyv.DataBaseApplication.dto.ReduceStockRequest;
import ru.shershnoyv.DataBaseApplication.entity.Product;
import ru.shershnoyv.DataBaseApplication.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Tag(name = "Products")
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @Operation(summary = "Create product")
    public ResponseEntity<Product> create(@RequestBody ProductRequest req) {
        Product p = productService.create(req.getName(), req.getPrice(), req.getStock(), req.getCategoryId());
        return ResponseEntity.ok(p);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update product")
    public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody ProductRequest req) {
        Product p = productService.update(id, req.getName(), req.getPrice(),
                req.getStock() == null ? 0 : req.getStock(), req.getCategoryId());
        return ResponseEntity.ok(p);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete product")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get product by id")
    public ResponseEntity<Product> get(@PathVariable Long id) {
        return ResponseEntity.ok(productService.get(id));
    }

    @GetMapping("/by-category/{categoryId}")
    @Operation(summary = "List products by category")
    public ResponseEntity<List<Product>> listByCategory(@PathVariable Long categoryId) {
        return ResponseEntity.ok(productService.listByCategory(categoryId));
    }

    @PostMapping("/reduce-stock")
    @Operation(summary = "Reduce stock for product")
    public ResponseEntity<Product> reduceStock(@RequestBody ReduceStockRequest req) {
        productService.reduceStock(req.getProductId(), req.getQuantity());
        return ResponseEntity.ok(productService.get(req.getProductId()));
    }

    @GetMapping("/low-stock")
    @Operation(summary = "Find low stock products")
    public ResponseEntity<List<Product>> lowStock(@RequestParam(defaultValue = "10") int threshold) {
        return ResponseEntity.ok(productService.findLowStock(threshold));
    }

    @GetMapping("/search")
    @Operation(summary = "Search products by name")
    public ResponseEntity<List<Product>> search(@RequestParam("q") String query) {
        return ResponseEntity.ok(productService.search(query));
    }
}