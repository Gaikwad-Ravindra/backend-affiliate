package com.affiliate.backend.controller;

import com.affiliate.backend.dto.CategoryRequest;
import com.affiliate.backend.model.Category;
import com.affiliate.backend.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController                  // JSON response deto (HTML nahi)
@RequestMapping("/api/categories")   // sarv URLs hya pasun suru hotat
public class CategoryController {

    private final CategoryService service;

    public CategoryController(CategoryService service) {   // Spring service deto
        this.service = service;
    }

    @GetMapping                  // GET /api/categories -> list
    public List<Category> getAll() {
        return service.getAll();
    }

    @PostMapping                 // POST /api/categories -> add
    // @RequestBody: JSON body CategoryRequest madhe convert kar
    // @Valid: @NotBlank che rules check kar
    public Category create(@Valid @RequestBody CategoryRequest req) {
        return service.create(req);
    }

    @PutMapping("/{id}")         // PUT /api/categories/1 -> edit
    // @PathVariable: URL madhla {id} ithe ghe
    public Category update(@PathVariable Long id, @Valid @RequestBody CategoryRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")      // DELETE /api/categories/1 -> delete
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}