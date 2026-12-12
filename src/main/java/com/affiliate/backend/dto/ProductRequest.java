package com.affiliate.backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequest {

    @NotNull                    // category id pahije (Category object nahi, fakt id)
    private Long categoryId;

    @NotBlank
    private String name;

    @NotBlank
    private String slug;

    private String brand;

    @NotNull
    @Positive                   // 0 kinva minus price chalnar nahi
    private BigDecimal price;

    private BigDecimal originalPrice;

    @NotBlank
    private String imageUrl;

    @NotBlank
    private String affiliateLink;

    @JsonProperty("isDeal")
    private boolean deal = false;
    private Long dealCategoryId;

    private String metaTitle;
    private String metaDescription;
    private String content;
}