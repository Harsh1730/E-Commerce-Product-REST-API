package com.harsh.ecomproject.controller;

import com.harsh.ecomproject.model.Product;
import com.harsh.ecomproject.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/")
    public String getProduct() {
        return "<h1> Hello</h1>";
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {

        return new ResponseEntity<>(service.getAllProduct(), HttpStatus.OK);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable int id) {
        Product product = service.getProductById(id);
        if (product == null) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(service.getProductById(id), HttpStatus.OK);
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart("product") Product product, @RequestPart("image") MultipartFile image) {
        try {
            Product p = service.addProduct(product, image);
            return new ResponseEntity<>(p, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>((Object) null, HttpStatus.NOT_MODIFIED);
        }
    }

    @GetMapping(value = "product/{id}/image", produces = {"image/jpeg", "image/png"})
    public byte[] getImage(@PathVariable int id) {
        return service.getProductById(id).getImage();
    }

    @PutMapping("product/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable int id, @RequestPart Product product, @RequestPart MultipartFile image) throws IOException {
        Product product1 = service.updateProduct(id, product, image);
        if (product1 != null) {
            return new ResponseEntity<>("updated", HttpStatus.OK);
        } else return new ResponseEntity<>("failed to update", HttpStatus.BAD_REQUEST);
    }

    @DeleteMapping("/product")
    public ResponseEntity<String> deleteProduct(@PathVariable int id) {
        Product product = service.getProductById(id);
        if (product == null) {
            return new ResponseEntity<>("Not deleted", HttpStatus.NOT_FOUND);
        }
        service.deleteProduct(id);
        return new ResponseEntity<>("deleted", HttpStatus.OK);
    }

    @GetMapping("/product/serach")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword) {
        List<Product> products = service.search(keyword);
        return new ResponseEntity<>(products, HttpStatus.OK);
    }
}
