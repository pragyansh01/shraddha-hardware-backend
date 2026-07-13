package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    private final List<Product> products = new CopyOnWriteArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @GetMapping
    public List<Product> getAllProducts() {
        return products;
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(
            @RequestParam("name") String name,
            @RequestParam("buyPrice") double buyPrice,
            @RequestParam("sellPrice") double sellPrice,
            @RequestParam("stockInfo") String stockInfo,
            @RequestParam(value = "image", required = false) MultipartFile image) throws IOException {

        Product product = new Product();
        product.setId(idGenerator.getAndIncrement());
        product.setName(name);
        product.setBuyPrice(buyPrice);
        product.setSellPrice(sellPrice);
        product.setStockInfo(stockInfo);

        if (image != null && !image.isEmpty()) {
            product.setImage(image.getBytes());
        }

        products.add(product);
        return ResponseEntity.ok(product);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable("id") Long id,
            @RequestParam("name") String name,
            @RequestParam("buyPrice") double buyPrice,
            @RequestParam("sellPrice") double sellPrice,
            @RequestParam("stockInfo") String stockInfo,
            @RequestParam(value = "image", required = false) MultipartFile image) throws IOException {

        for (Product prod : products) {
            if (prod.getId().equals(id)) {
                prod.setName(name);
                prod.setBuyPrice(buyPrice);
                prod.setSellPrice(sellPrice);
                prod.setStockInfo(stockInfo);
                if (image != null && !image.isEmpty()) {
                    prod.setImage(image.getBytes());
                }
                return ResponseEntity.ok(prod);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable("id") Long id) {
        boolean removed = products.removeIf(prod -> prod.getId().equals(id));
        if (removed) {
            return ResponseEntity.ok("Record successfully purged");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}