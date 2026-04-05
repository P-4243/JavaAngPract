package com.practice.JavaAng.Controller;

import com.practice.JavaAng.DTO.ProductDTO;
import com.practice.JavaAng.Entity.Product;
import com.practice.JavaAng.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/product")
public class ProductController {
private final ProductService productService;

@PostMapping("/add")
public ResponseEntity<ProductDTO> createProduct(@Valid @RequestBody ProductDTO dto)
{
    ProductDTO savedProduct=productService.saveNewProduct(dto);
    return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
}

@GetMapping("/activity")
    public ResponseEntity<List<ProductDTO>> getActiveProduct()
    {
        List<ProductDTO> products=productService.getAllAvailableProducts();
        return ResponseEntity.ok(products);
    }
}
