package com.affiliate.backend.service;

import com.affiliate.backend.dto.ProductRequest;
import com.affiliate.backend.exception.ResourceNotFoundException;
import com.affiliate.backend.model.Category;
import com.affiliate.backend.model.DealCategory;
import com.affiliate.backend.model.Product;
import com.affiliate.backend.repository.CategoryRepository;
import com.affiliate.backend.repository.DealCategoryRepository;
import com.affiliate.backend.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepo;
    private final CategoryRepository categoryRepo;   // category id check karnyasathi
    private final DealCategoryRepository dealCategoryRepo;

    public ProductService(
            ProductRepository productRepo,
            CategoryRepository categoryRepo,
            DealCategoryRepository dealCategoryRepo
    ) {
        this.productRepo = productRepo;
        this.categoryRepo = categoryRepo;
        this.dealCategoryRepo = dealCategoryRepo;
    }

    // Sarv products
    public List<Product> getAll() {
        return productRepo.findAll();
    }

    // Ek category cha products (category page sathi)
    public List<Product> getByCategorySlug(String categorySlug) {
        return productRepo.findByCategorySlug(categorySlug);
    }

    public List<Product> getDeals(String categorySlug, String dealCategorySlug) {
        if (dealCategorySlug != null) {
            return productRepo.findByDealTrueAndDealCategorySlug(dealCategorySlug);
        }
        if (categorySlug != null) {
            return productRepo.findByDealTrueAndCategorySlug(categorySlug);
        }
        return productRepo.findByDealTrue();
    }

    public Product getDealBySlug(String slug) {
        return productRepo.findBySlugAndDealTrue(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Deal not found"));
    }

    // Ek product (product page sathi)
    public Product getBySlug(String slug) {
        return productRepo.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
    }

    // Navin product banav
    public Product create(ProductRequest req) {
        if (productRepo.existsBySlug(req.getSlug())) {
            throw new IllegalArgumentException("Slug already exists");
        }
        Product p = new Product();
        fillProduct(p, req);               // data bharto (create ani update donhi madhe same kaam)
        return productRepo.save(p);
    }

    // Jhuna product edit kar
    public Product update(Long id, ProductRequest req) {
        Product p = productRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        if (productRepo.existsBySlugAndIdNot(req.getSlug(), id)) {
            throw new IllegalArgumentException("Slug already exists");
        }
        fillProduct(p, req);
        return productRepo.save(p);
    }

    // Delete
    public void delete(Long id) {
        if (!productRepo.existsById(id)) {
            throw new ResourceNotFoundException("Product not found");
        }
        productRepo.deleteById(id);
    }

    // Request cha data Product madhe bharto. Repeat code nako mhanun ek method.
    private void fillProduct(Product p, ProductRequest req) {
        // categoryId varun Category shodh, nasel tar 404
        Category category = categoryRepo.findById(req.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        p.setCategory(category);
        p.setName(req.getName());
        p.setSlug(req.getSlug());
        p.setBrand(req.getBrand());
        p.setPrice(req.getPrice());
        p.setOriginalPrice(req.getOriginalPrice());
        p.setImageUrl(req.getImageUrl());
        p.setAffiliateLink(req.getAffiliateLink());
        p.setDeal(req.isDeal());
        if (req.isDeal()) {
            if (req.getDealCategoryId() == null) {
                throw new IllegalArgumentException("Deal category is required for products marked as deals");
            }
            DealCategory dealCategory = dealCategoryRepo.findById(req.getDealCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Deal category not found"));
            p.setDealCategory(dealCategory);
        } else {
            p.setDealCategory(null);
        }
        p.setMetaTitle(req.getMetaTitle());
        p.setMetaDescription(req.getMetaDescription());
        p.setContent(req.getContent());
    }
}