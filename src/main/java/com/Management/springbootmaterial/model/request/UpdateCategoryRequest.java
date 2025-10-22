package com.Management.springbootmaterial.model.request;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateCategoryRequest {
    
    private long id;

    private String name;
}
