package com.affiliate.backend.controller;

import com.affiliate.backend.dto.DealCategoryRequest;
import com.affiliate.backend.model.DealCategory;
import com.affiliate.backend.service.DealCategoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/deal-categories")
public class DealCategoryController {

    private final DealCategoryService service;

    public DealCategoryController(DealCategoryService service) {
        this.service = service;
    }

    @GetMapping
    public List<DealCategory> getAll() {
        return service.getAll();
    }

    @PostMapping
    public DealCategory create(@Valid @RequestBody DealCategoryRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public DealCategory update(
            @PathVariable Long id,
            @Valid @RequestBody DealCategoryRequest request
    ) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
