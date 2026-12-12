package com.affiliate.backend.repository;

import com.affiliate.backend.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository<Category, Long>:
//   Category = konta table, Long = id cha type
// Yamule free madhe milat: save(), findAll(), findById(), deleteById(), existsById()
public interface CategoryRepository extends JpaRepository<Category, Long> {

    boolean existsBySlug(String slug);

    // "ha slug dusrya kontya category la ahe ka?" (aaplya id sivay)
    boolean existsBySlugAndIdNot(String slug, Long id);
}