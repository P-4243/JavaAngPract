package com.practice.JavaAng.Service;

import com.practice.JavaAng.DTO.ProductDTO;
import com.practice.JavaAng.Entity.Category;
import com.practice.JavaAng.Entity.Product;
import com.practice.JavaAng.Respository.CategoryRepository;
import com.practice.JavaAng.Respository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static java.util.stream.Collectors.toList;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Transactional
    public ProductDTO saveNewProduct(ProductDTO dto)
    {
        Category category=categoryRepository.findByCatName(dto.getCategory())
                .orElseGet(()->
                {
                    return categoryRepository.save(Category.builder()
                                    .catName(dto.getCategory())
                                    .build());
                });

        Product product=Product.builder()
                .name(dto.getName())
                .price(dto.getPrice())
                .category(category)
                .stock(dto.getStock())
                .isFlashSaleActive(true)//// Start sale immediately for new HU products
                .build();

        return convertToDTO(productRepository.save(product));
    }

    public List<ProductDTO> getAllAvailableProducts() {
        return productRepository.findAll().stream()
                .filter(p -> p.getStock() !=null && p.getStock() > 0)
                .map(this::convertToDTO)
                .collect(toList());
    }

    @Transactional
    public String buyProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        if (product.getStock() == null || product.getStock() <= 0) {
            throw new RuntimeException("Product out of stock!");
        }

        product.setStock(product.getStock() - 1);
        productRepository.save(product);

        return "Successfully purchased " + product.getName();
    }



    private ProductDTO convertToDTO(Product product) {
        return ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .category(product.getCategory()!=null?product.getCategory().getCatName():"UnCategorised")
                .stock(product.getStock())
                .build();
    }
}
