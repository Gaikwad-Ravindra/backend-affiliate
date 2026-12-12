
package com.affiliate.backend.service;

import com.affiliate.backend.dto.CategoryRequest;
import com.affiliate.backend.exception.ResourceNotFoundException;
import com.affiliate.backend.model.Category;
import com.affiliate.backend.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;

@Service
public class CategoryService {

    private final CategoryRepository repo;

    public CategoryService(CategoryRepository repo) {
        this.repo = repo;
    }

    // Get all categories
    public List<Category> getAll() {
        return repo.findAll();
    }

    // Create single category
    public Category create(CategoryRequest req) {
        if (repo.existsBySlug(req.getSlug())) {
            throw new IllegalArgumentException("Slug already exists");
        }

        Category c = new Category();
        c.setName(req.getName());
        c.setSlug(req.getSlug());

        return repo.save(c);
    }

    // Create multiple categories
    public List<Category> createAll(List<CategoryRequest> requests) {

        List<Category> categories = new ArrayList<>();

        for (CategoryRequest req : requests) {

            if (repo.existsBySlug(req.getSlug())) {
                throw new IllegalArgumentException(
                        "Slug already exists: " + req.getSlug()
                );
            }

            Category c = new Category();
            c.setName(req.getName());
            c.setSlug(req.getSlug());

            categories.add(c);
        }

        return repo.saveAll(categories);
    }

    // Update category
    public Category update(Long id, CategoryRequest req) {
        Category c = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found"));

        c.setName(req.getName());
        c.setSlug(req.getSlug());

        return repo.save(c);
    }

    // Delete category
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Category not found");
        }

        repo.deleteById(id);
    }
}
