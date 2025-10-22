package com.Management.springbootmaterial.model.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateCategoryRequest {
    
    @NotNull(message = "Tên danh mục rỗng")
    @NotEmpty(message = "Tên danh mục rỗng")
    @Size(min=3,max=50,message="Độ dài danh mục từ 5-50 ký tự")
    private String name;
}
