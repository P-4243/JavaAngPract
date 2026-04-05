package com.practice.JavaAng.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor

@NoArgsConstructor
@Data
public class ProductDTO {
    private Long id;
    private String name;
    private Double price;
    private String category;//DTOs should be simple. We don't want to send the whole Category object to the frontend
    private Integer stock;
}
