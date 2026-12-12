package com.affiliate.backend.repository;

import com.affiliate.backend.model.DealCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DealCategoryRepository extends JpaRepository<DealCategory, Long> {

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, Long id);

    List<DealCategory> findAllByOrderByIdAsc();
}
