package com.affiliate.backend.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoryRequest {

    @NotBlank   // rikama kinva fakt space chalnar nahi (validation)
    private String name;

    @NotBlank
    private String slug;
}
