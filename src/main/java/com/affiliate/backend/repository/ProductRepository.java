    package com.affiliate.backend.repository;

    import com.affiliate.backend.model.Product;
    import org.springframework.data.jpa.repository.JpaRepository;

    import java.util.List;
    import java.util.Optional;

    public interface ProductRepository extends JpaRepository <Product, Long> {


        boolean existsBySlug(String slug);

        // Update vela: dusrya product kade ha slug ahe ka (aaplya id sivay)
        boolean existsBySlugAndIdNot(String slug, Long id);

        Optional<Product> findBySlug(String slug);

        // Category page sathi: category cha slug varun sarv products (Spring naav vachun SQL banvto)
        List<Product> findByCategorySlug(String categorySlug);

        List<Product> findByDealTrue();

        List<Product> findByDealTrueAndCategorySlug(String categorySlug);

        List<Product> findByDealTrueAndDealCategorySlug(String dealCategorySlug);

        Optional<Product> findBySlugAndDealTrue(String slug);

        boolean existsByDealCategoryId(Long dealCategoryId);



    }
