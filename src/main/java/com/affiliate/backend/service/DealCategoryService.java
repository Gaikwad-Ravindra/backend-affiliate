package com.affiliate.backend.service;

import com.affiliate.backend.dto.DealCategoryRequest;
import com.affiliate.backend.exception.ResourceNotFoundException;
import com.affiliate.backend.model.DealCategory;
import com.affiliate.backend.repository.DealCategoryRepository;
import com.affiliate.backend.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DealCategoryService {

    private final DealCategoryRepository dealCategoryRepository;
    private final ProductRepository productRepository;

    public DealCategoryService(
            DealCategoryRepository dealCategoryRepository,
            ProductRepository productRepository
    ) {
        this.dealCategoryRepository = dealCategoryRepository;
        this.productRepository = productRepository;
    }

    public List<DealCategory> getAll() {
        return dealCategoryRepository.findAllByOrderByIdAsc();
    }

    public DealCategory create(DealCategoryRequest request) {
        if (dealCategoryRepository.existsBySlug(request.getSlug())) {
            throw new IllegalArgumentException("Slug already exists");
        }

        DealCategory category = new DealCategory();
        category.setName(request.getName());
        category.setSlug(request.getSlug());
        return dealCategoryRepository.save(category);
    }

    public DealCategory update(Long id, DealCategoryRequest request) {
        DealCategory category = dealCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Deal category not found"));

        if (dealCategoryRepository.existsBySlugAndIdNot(request.getSlug(), id)) {
            throw new IllegalArgumentException("Slug already exists");
        }

        category.setName(request.getName());
        category.setSlug(request.getSlug());
        return dealCategoryRepository.save(category);
    }

    public void delete(Long id) {
        if (!dealCategoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Deal category not found");
        }
        if (productRepository.existsByDealCategoryId(id)) {
            throw new IllegalArgumentException("Remove assigned deals before deleting this deal category");
        }
        dealCategoryRepository.deleteById(id);
    }
}
