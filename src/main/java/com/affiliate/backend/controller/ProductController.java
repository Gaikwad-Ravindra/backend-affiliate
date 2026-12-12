package com.affiliate.backend.controller;

import com.affiliate.backend.dto.ProductRequest;
import com.affiliate.backend.model.Product;
import com.affiliate.backend.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // GET /api/products                     -> sarv products
    // GET /api/products?category=laptops    -> fakt laptops (category page)
    @GetMapping
    public List<Product> getAll(@RequestParam(required = false) String category) {
        if (category != null) {
            return service.getByCategorySlug(category);
        }
        return service.getAll();
    }

    // GET /api/products/slug/hp-pavilion-15 -> ek product (product page)
    @GetMapping("/slug/{slug}")
    public Product getBySlug(@PathVariable String slug) {
        return service.getBySlug(slug);
    }

    // POST /api/products -> add
    @PostMapping
    public Product create(@Valid @RequestBody ProductRequest req) {
        return service.create(req);
    }

    // PUT /api/products/1 -> edit
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @Valid @RequestBody ProductRequest req) {
        return service.update(id, req);
    }

    // DELETE /api/products/1 -> delete
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}