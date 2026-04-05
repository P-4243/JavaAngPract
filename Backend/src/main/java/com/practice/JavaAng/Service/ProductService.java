package com.practice.JavaAng.Service;

import com.practice.JavaAng.DTO.ProductDTO;
import com.practice.JavaAng.Entity.Product;
import com.practice.JavaAng.Respository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;
import static java.util.stream.Collectors.toList;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public List<ProductDTO> getAllAvailableProducts() {
        return productRepository.findAll().stream()
                .filter(p -> p.getStock() > 0)
                .map(this::convertToDTO)
                .collect(toList());
    }

    @Transactional
    public ProductDTO saveNewProduct(ProductDTO dto)
    {
        Product product=Product.builder()
                .name(dto.getName())
                .price(dto.getPrice())
                //.category(dto.getCategory())
                .stock(dto.getStock())
                .build();

        Product savedEntity=productRepository.save(product);
        return convertToDTO(savedEntity);
    }


    private ProductDTO convertToDTO(Product product) {
        return ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .category(product.getCategory() != null ? product.getCategory().getName():"General")
                .stock(product.getStock())
                .build();
    }
}
