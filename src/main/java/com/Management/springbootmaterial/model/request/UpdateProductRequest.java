package com.Management.springbootmaterial.model.request;

import java.util.Set;

import com.Management.springbootmaterial.entities.Category;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateProductRequest {

    private long id;

    private String name;

    private long price;

    private int quantity;

    private String unit;

    private String description;

    private Set<Long> categoryIds;
}
    