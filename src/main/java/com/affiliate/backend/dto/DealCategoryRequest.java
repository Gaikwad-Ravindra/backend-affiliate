package com.affiliate.backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DealCategoryRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String slug;
}
