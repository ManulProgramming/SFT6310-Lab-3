package com.example.lab_3.Controller;

import com.example.lab_3.DTO.Product.ProductCreateDto;
import com.example.lab_3.DTO.Product.ProductResponseDto;
import com.example.lab_3.Model.IdGenerator;
import com.example.lab_3.Model.Product;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/product")
public class ProductController {
    private final Map<Long, Product> products = new HashMap<>();
    private ProductResponseDto toDto(Product product) {
        ProductResponseDto dto = new ProductResponseDto();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        return dto;
    }
    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getProductByName(@RequestParam(value="name", required = false) String name, @RequestParam(value="min", required = false) Double minPrice, @RequestParam(value="max", required = false) Double maxPrice) {
        return ResponseEntity.ok(products.values().stream()
                .filter(p -> name == null || p.getName().toLowerCase().contains(name.toLowerCase()))
                .filter(p -> minPrice == null || p.getPrice() >= minPrice)
                .filter(p -> maxPrice == null || p.getPrice() <= maxPrice)
                .map(this::toDto)
                .toList());
    }
    @PostMapping
    public ResponseEntity<ProductResponseDto> addProduct(@Valid @RequestBody ProductCreateDto dto) {
        Product product = new Product();
        product.setId(IdGenerator.nextId());
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        products.put(product.getId(), product);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(product));
    }
    @DeleteMapping
    public ResponseEntity<ProductResponseDto> deleteProductById(@RequestParam long id) {
        Product product = products.get(id);
        if (product == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        products.remove(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(toDto(product));
    }
    @PutMapping
    public ResponseEntity<ProductResponseDto> updateProduct(@RequestParam long id, @Valid @RequestBody ProductCreateDto dto){
        Product product = products.get(id);
        if (product == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        return ResponseEntity.ok(toDto(product));
    }
}
