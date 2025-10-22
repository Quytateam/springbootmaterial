package com.Management.springbootmaterial.model.request;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EnableCategoryRequest {
    private long id;

    private int enable;
}
