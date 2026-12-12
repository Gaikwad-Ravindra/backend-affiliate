package com.affiliate.backend.controller;

import com.affiliate.backend.model.Product;
import com.affiliate.backend.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/deals")
public class DealController {

    private final ProductService service;

    public DealController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<Product> getDeals(
            @RequestParam(name = "category", required = false) String category,
            @RequestParam(name = "dealCategory", required = false) String dealCategory
    ) {
        return service.getDeals(category, dealCategory);
    }

    @GetMapping("/slug/{slug}")
    public Product getBySlug(@PathVariable String slug) {
        return service.getDealBySlug(slug);
    }
}
