package com.practice.JavaAng.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor

@NoArgsConstructor
public class ProductDTO {
    private Long id;
    @NotBlank(message = "product name is required")
    private String name;
    @Min(value=0,message="price cant be neg")
    private Double price;
    @NotBlank(message = "Category is required")
    private String category;//DTOs should be simple. We don't want to send the whole Category object to the frontend
    @NotBlank(message = "Stock cannot be null")
    @Min(value = 1,message = "Stock must be at least 1")
    private Integer stock;
    private Boolean isFlashSaleActive;
}
