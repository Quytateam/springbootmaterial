package com.Management.springbootmaterial.model.request;

import java.util.Set;

import jakarta.validation.constraints.*;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateProductRequest {
    @NotNull(message = "Name is required")
    @NotEmpty(message = "Name is required")
    // @Schema(description = "Name of the product", example = "Laptop", required = true)
    @Size(min = 3, max = 100, message = "Name must be between 3 and 100 characters")
    private String name;

    @Min(value = 1, message = "Price must be greater than 0")
    private long price;

    // @Schema(description = "Số lượng sản phẩm",example="12")
    @Min(value = 0, message = "Số lượng sản phẩm phải >= 0")
    private int quantity;

    private String unit;

    @NotNull(message = "Description is required")
    @NotEmpty(message = "Description is required")
    @Size(min = 3, message = "Description must be at least 3 characters")
    private String description;

    @NotNull(message = "Category is required")
    private Set<Long> categoryIds;
}
