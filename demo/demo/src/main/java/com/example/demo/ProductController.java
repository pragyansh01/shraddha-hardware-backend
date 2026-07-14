package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    // 1. PUBLIC SHOWCASE ROUTE (GET ALL)
    @GetMapping
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // 2. WAREHOUSE MANAGEMENT LOCK ENGINE (POST)
    @PostMapping
    public ResponseEntity<?> addProduct(
            @RequestHeader("X-Admin-Secret") String secret,
            @RequestParam("name") String name,
            @RequestParam("buyPrice") Double buyPrice,
            @RequestParam("sellPrice") Double sellPrice,
            @RequestParam("stockInfo") Integer stockInfo,
            @RequestParam(value = "image", required = false) MultipartFile imageFile) throws IOException {
        
        if (!"TeraPassword123".equals(secret)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Security Key Credentials.");
        }

        Product product = new Product();
        product.setName(name);
        product.setBuyPrice(buyPrice);
        product.setSellPrice(sellPrice);
        product.setStockInfo(stockInfo);

        if (imageFile != null && !imageFile.isEmpty()) {
            product.setImage(java.util.Base64.getEncoder().encodeToString(imageFile.getBytes()));
        }

        productRepository.save(product);
        return ResponseEntity.ok().body("{\"status\":\"success\"}");
    }

    // 3. AUTO-SUBTRACT & QUANTITY SYNC GATEWAY (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(
            @RequestHeader("X-Admin-Secret") String secret,
            @PathVariable Long id,
            @RequestParam("name") String name,
            @RequestParam("buyPrice") Double buyPrice,
            @RequestParam("sellPrice") Double sellPrice,
            @RequestParam("stockInfo") Integer stockInfo,
            @RequestParam(value = "image", required = false) MultipartFile imageFile) throws IOException {

        if (!"TeraPassword123".equals(secret)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Security Key Credentials.");
        }

        return productRepository.findById(id).map(product -> {
            product.setName(name);
            product.setBuyPrice(buyPrice);
            product.setSellPrice(sellPrice);
            product.setStockInfo(stockInfo); 
            
            if (imageFile != null && !imageFile.isEmpty()) {
                try {
                    product.setImage(java.util.Base64.getEncoder().encodeToString(imageFile.getBytes()));
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            productRepository.save(product);
            return ResponseEntity.ok().body("{\"status\":\"success\"}");
        }).orElse(ResponseEntity.notFound().build());
    }

    // 4. PURGE CONTROL ROUTE (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@RequestHeader("X-Admin-Secret") String secret, @PathVariable Long id) {
        if (!"TeraPassword123".equals(secret)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Security Key Credentials.");
        }
        productRepository.deleteById(id);
        return ResponseEntity.ok().body("{\"status\":\"success\"}");
    }
}
