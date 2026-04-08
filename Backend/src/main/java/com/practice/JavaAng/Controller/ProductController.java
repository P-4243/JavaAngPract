package com.practice.JavaAng.Controller;

import com.practice.JavaAng.DTO.ProductDTO;
import com.practice.JavaAng.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/product")
public class ProductController {
    private final ProductService productService;

    @PostMapping("/add")
    public ResponseEntity<ProductDTO> createProduct(@Valid @RequestBody ProductDTO dto) {
        ProductDTO savedProduct = productService.saveNewProduct(dto);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    }

    @GetMapping("/active")
    public ResponseEntity<List<ProductDTO>> getActiveProduct() {
        List<ProductDTO> products = productService.getAllAvailableProducts();
        return ResponseEntity.ok(products);
    }

    @PostMapping("/buy/{id}")
    public CompletableFuture<String> buyProduct(@PathVariable Long id) {
        // Optimization: Run the heavy DB update in a separate thread
        return CompletableFuture.supplyAsync(() -> productService.buyProduct(id));
    }

}
