package com.affiliate.backend.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Data   //For Lombok
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    // Ek product cha ek category. Ek category madhe anek products (Many products -> One category)
    // Database madhe product table madhe category_id column banto

    @ManyToOne (optional = false)
    @JoinColumn(name = "category_id")
    private Category category;

    @Column(nullable = false)
    private String name;            // Pigeon Kessel 1.2 L Kettle

    @Column(nullable = false, unique = true)
    private String slug;

    private String brand;

    @Column(nullable = false)
    private BigDecimal price;

    private BigDecimal originalPrice;   // 1695 (nasel tar null chalto)

    @Column(nullable = false, length = 1000)
    private String imageUrl;        // Cloudinary cha link

    @Column(nullable = false, length = 1000)
    private String affiliateLink;   // Buy Now cha link

    @JsonProperty("isDeal")
    @Column(name = "is_deal", nullable = false, columnDefinition = "boolean default false")
    private boolean deal = false;

    @ManyToOne
    @JoinColumn(name = "deal_category_id")
    private DealCategory dealCategory;

    @Column(length = 500)
    private String metaTitle;       // SEO title
    private String metaDescription; // SEO description

    @Column(columnDefinition = "TEXT")   // lamb content sathi
    private String content;         // product cha full description

}
